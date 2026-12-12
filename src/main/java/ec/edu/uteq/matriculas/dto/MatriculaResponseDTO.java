package ec.edu.uteq.matriculas.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record MatriculaResponseDTO(
        Long id,
        String codigo,
        String cedula,
        String estudiante,
        String carrera,
        String periodoAcademico,
        Integer semestre,
        Integer creditosInscritos,
        BigDecimal valorArancel,
        LocalDate fechaRegistro,
        Boolean estado
) {}