package ec.edu.uteq.matriculas.service;

import ec.edu.uteq.matriculas.component.GeneradorCodigo;
import ec.edu.uteq.matriculas.dto.MatriculaPatchDTO;
import ec.edu.uteq.matriculas.dto.MatriculaRequestDTO;
import ec.edu.uteq.matriculas.dto.MatriculaResponseDTO;
import ec.edu.uteq.matriculas.error.BusinessRuleException;
import ec.edu.uteq.matriculas.error.DuplicateResourceException;
import ec.edu.uteq.matriculas.error.ResourceNotFoundException;
import ec.edu.uteq.matriculas.model.Matricula;
import ec.edu.uteq.matriculas.repository.MatriculaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class MatriculaService {

    private final MatriculaRepository repository;
    private final GeneradorCodigo generadorCodigo;

    public MatriculaService(MatriculaRepository repository, GeneradorCodigo generadorCodigo) {
        this.repository = repository;
        this.generadorCodigo = generadorCodigo;
    }

    @Transactional(readOnly = true)
    public List<MatriculaResponseDTO> listarTodas() {
        return repository.findAll().stream().map(this::toResponseDTO).toList();
    }

    @Transactional(readOnly = true)
    public MatriculaResponseDTO obtenerPorId(Long id) {
        return toResponseDTO(buscarEntidadPorId(id));
    }

    @Transactional
    public MatriculaResponseDTO crear(MatriculaRequestDTO dto) {
        boolean estadoInicial = dto.estado() != null ? dto.estado() : true;
        validarReglasNegocio(dto.cedula(), dto.periodoAcademico(), dto.semestre(), dto.creditosInscritos(), estadoInicial, null);

        Matricula matricula = new Matricula();
        copiarDatos(dto, matricula);
        matricula.setEstado(estadoInicial);

        Matricula guardada = repository.save(matricula);
        guardada.setCodigo(generadorCodigo.generar(guardada.getId()));

        return toResponseDTO(repository.save(guardada));
    }

    @Transactional
    public MatriculaResponseDTO actualizarCompleto(Long id, MatriculaRequestDTO dto) {
        Matricula matricula = buscarEntidadPorId(id);

        boolean nuevoEstado = (dto.estado() != null) ? dto.estado() : matricula.getEstado();
        if (!matricula.getEstado() && !nuevoEstado) {
            throw new BusinessRuleException("No se puede modificar una matrícula inactiva. Envíe 'estado: true' para reactivarla.");
        }

        validarReglasNegocio(dto.cedula(), dto.periodoAcademico(), dto.semestre(), dto.creditosInscritos(), nuevoEstado, id);

        copiarDatos(dto, matricula);
        matricula.setEstado(nuevoEstado);

        return toResponseDTO(repository.save(matricula));
    }

    @Transactional
    public MatriculaResponseDTO actualizarParcial(Long id, MatriculaPatchDTO dto) {
        Matricula matricula = buscarEntidadPorId(id);

        boolean reactivando = dto.estado() != null && dto.estado();
        if (!matricula.getEstado() && !reactivando) {
            throw new BusinessRuleException("No se puede modificar una matrícula inactiva. Envíe 'estado: true' para reactivarla.");
        }

        if (dto.cedula() != null) matricula.setCedula(dto.cedula());
        if (dto.estudiante() != null) matricula.setEstudiante(dto.estudiante());
        if (dto.carrera() != null) matricula.setCarrera(dto.carrera());
        if (dto.periodoAcademico() != null) matricula.setPeriodoAcademico(dto.periodoAcademico());
        if (dto.semestre() != null) matricula.setSemestre(dto.semestre());
        if (dto.creditosInscritos() != null) matricula.setCreditosInscritos(dto.creditosInscritos());
        if (dto.valorArancel() != null) matricula.setValorArancel(dto.valorArancel());
        if (dto.fechaRegistro() != null) matricula.setFechaRegistro(dto.fechaRegistro());
        if (dto.estado() != null) matricula.setEstado(dto.estado());

        validarReglasNegocio(
                matricula.getCedula(),
                matricula.getPeriodoAcademico(),
                matricula.getSemestre(),
                matricula.getCreditosInscritos(),
                matricula.getEstado(),
                id
        );

        return toResponseDTO(repository.save(matricula));
    }

    @Transactional
    public void eliminar(Long id) {
        Matricula matricula = buscarEntidadPorId(id);
        repository.delete(matricula);
    }

    @Transactional(readOnly = true)
    public List<MatriculaResponseDTO> listarActivas() {
        return repository.findByEstadoTrue().stream().map(this::toResponseDTO).toList();
    }

    @Transactional(readOnly = true)
    public long contarTotal() {
        return repository.count();
    }

    @Transactional(readOnly = true)
    public List<MatriculaResponseDTO> buscarPorEstudiante(String valor) {
        return repository.findByEstudianteContainingIgnoreCaseOrCedulaContaining(valor, valor)
                .stream().map(this::toResponseDTO).toList();
    }

    @Transactional(readOnly = true)
    public List<MatriculaResponseDTO> filtrarPorCarrera(String carrera) {
        return repository.findByCarreraIgnoreCase(carrera)
                .stream().map(this::toResponseDTO).toList();
    }

    private Matricula buscarEntidadPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Matrícula no encontrada con ID: " + id));
    }

    private void validarReglasNegocio(String cedula, String periodo, Integer semestre, Integer creditos, Boolean estado, Long idExcluir) {
        if (Boolean.TRUE.equals(estado)) {
            boolean duplicada = (idExcluir == null)
                    ? repository.existsByCedulaAndPeriodoAcademicoAndEstadoTrue(cedula, periodo)
                    : repository.existsByCedulaAndPeriodoAcademicoAndEstadoTrueAndIdNot(cedula, periodo, idExcluir);
            if (duplicada) {
                throw new DuplicateResourceException("El estudiante con cédula " + cedula + " ya tiene una matrícula activa en el período " + periodo);
            }
        }
        if (semestre == 1 && creditos > 20) {
            throw new BusinessRuleException("Los estudiantes de primer semestre no pueden inscribir más de 20 créditos.");
        }
    }

    private void copiarDatos(MatriculaRequestDTO dto, Matricula entity) {
        entity.setCedula(dto.cedula());
        entity.setEstudiante(dto.estudiante());
        entity.setCarrera(dto.carrera());
        entity.setPeriodoAcademico(dto.periodoAcademico());
        entity.setSemestre(dto.semestre());
        entity.setCreditosInscritos(dto.creditosInscritos());
        entity.setValorArancel(dto.valorArancel());
        entity.setFechaRegistro(dto.fechaRegistro());
    }

    private MatriculaResponseDTO toResponseDTO(Matricula m) {
        return new MatriculaResponseDTO(
                m.getId(), m.getCodigo(), m.getCedula(), m.getEstudiante(),
                m.getCarrera(), m.getPeriodoAcademico(), m.getSemestre(),
                m.getCreditosInscritos(), m.getValorArancel(),
                m.getFechaRegistro(), m.getEstado()
        );
    }
}