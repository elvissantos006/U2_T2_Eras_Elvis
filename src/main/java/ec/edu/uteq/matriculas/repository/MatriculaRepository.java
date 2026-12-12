package ec.edu.uteq.matriculas.repository;

import ec.edu.uteq.matriculas.model.Matricula;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MatriculaRepository extends JpaRepository<Matricula, Long> {

    List<Matricula> findByEstadoTrue();

    List<Matricula> findByEstudianteContainingIgnoreCaseOrCedulaContaining(
            String estudiante, String cedula);

    List<Matricula> findByCarreraIgnoreCase(String carrera);

    boolean existsByCedulaAndPeriodoAcademicoAndEstadoTrue(
            String cedula, String periodoAcademico);

    boolean existsByCedulaAndPeriodoAcademicoAndEstadoTrueAndIdNot(
            String cedula, String periodoAcademico, Long id);
}