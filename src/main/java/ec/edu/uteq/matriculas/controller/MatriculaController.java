package ec.edu.uteq.matriculas.controller;

import ec.edu.uteq.matriculas.dto.MatriculaPatchDTO;
import ec.edu.uteq.matriculas.dto.MatriculaRequestDTO;
import ec.edu.uteq.matriculas.dto.MatriculaResponseDTO;
import ec.edu.uteq.matriculas.service.MatriculaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/matriculas")
public class MatriculaController {

    private final MatriculaService service;

    public MatriculaController(MatriculaService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<MatriculaResponseDTO>> listar() {
        return ResponseEntity.ok(service.listarTodas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MatriculaResponseDTO> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(service.obtenerPorId(id));
    }

    @PostMapping
    public ResponseEntity<MatriculaResponseDTO> crear(@Valid @RequestBody MatriculaRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MatriculaResponseDTO> actualizarCompleto(
            @PathVariable Long id,
            @Valid @RequestBody MatriculaRequestDTO dto) {
        return ResponseEntity.ok(service.actualizarCompleto(id, dto));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<MatriculaResponseDTO> actualizarParcial(
            @PathVariable Long id,
            @Valid @RequestBody MatriculaPatchDTO dto) {
        return ResponseEntity.ok(service.actualizarParcial(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/activos")
    public ResponseEntity<List<MatriculaResponseDTO>> listarActivos() {
        return ResponseEntity.ok(service.listarActivas());
    }

    @GetMapping("/total")
    public ResponseEntity totalRegistros() {
        return ResponseEntity.ok(Map.of("total",service.contarTotal()));
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<MatriculaResponseDTO>> buscar(@RequestParam String valor) {
        return ResponseEntity.ok(service.buscarPorEstudiante(valor));
    }

    @GetMapping("/filtrar")
    public ResponseEntity<List<MatriculaResponseDTO>> filtrar(@RequestParam String criterio) {
        return ResponseEntity.ok(service.filtrarPorCarrera(criterio));
    }
}