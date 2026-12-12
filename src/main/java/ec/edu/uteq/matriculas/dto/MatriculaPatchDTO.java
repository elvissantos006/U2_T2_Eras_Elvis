package ec.edu.uteq.matriculas.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;

public record MatriculaPatchDTO(
        @Pattern(regexp = "\\d{10}", message = "La cédula debe tener 10 dígitos")
        String cedula,

        @Size(min = 5, max = 100, message = "El nombre debe tener entre 5 y 100 caracteres")
        String estudiante,

        String carrera,

        @Pattern(regexp = "\\d{4}-[12]", message = "Formato de período inválido (ejemplo: 2026-1)")
        String periodoAcademico,

        @Min(value = 1, message = "El semestre mínimo es 1")
        @Max(value = 9, message = "El semestre máximo es 9")
        Integer semestre,

        @Min(value = 1, message = "Mínimo 1 crédito")
        @Max(value = 30, message = "Máximo 30 créditos")
        Integer creditosInscritos,

        @DecimalMin(value = "0.00", message = "El arancel no puede ser negativo")
        BigDecimal valorArancel,

        @PastOrPresent(message = "La fecha de registro no puede ser futura")
        LocalDate fechaRegistro,

        Boolean estado
) {}