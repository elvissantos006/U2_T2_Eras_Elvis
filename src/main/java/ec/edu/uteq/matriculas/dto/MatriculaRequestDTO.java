package ec.edu.uteq.matriculas.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;

public record MatriculaRequestDTO(
        @NotBlank(message = "La cédula es obligatoria")
        @Pattern(regexp = "\\d{10}", message = "La cédula debe tener 10 dígitos")
        String cedula,

        @NotBlank(message = "El nombre del estudiante es obligatorio")
        @Size(min = 5, max = 100, message = "El nombre debe tener entre 5 y 100 caracteres")
        String estudiante,

        @NotBlank(message = "La carrera es obligatoria")
        String carrera,

        @NotBlank(message = "El período académico es obligatorio")
        @Pattern(regexp = "\\d{4}-[12]", message = "Formato de período inválido (ejemplo: 2026-1)")
        String periodoAcademico,

        @NotNull(message = "El semestre es obligatorio")
        @Min(value = 1, message = "El semestre mínimo es 1")
        @Max(value = 9, message = "El semestre máximo es 9")
        Integer semestre,

        @NotNull(message = "Los créditos inscritos son obligatorios")
        @Min(value = 1, message = "Mínimo 1 crédito")
        @Max(value = 30, message = "Máximo 30 créditos")
        Integer creditosInscritos,

        @NotNull(message = "El valor del arancel es obligatorio")
        @DecimalMin(value = "0.00", message = "El arancel no puede ser negativo")
        BigDecimal valorArancel,

        @NotNull(message = "La fecha de registro es obligatoria")
        @PastOrPresent(message = "La fecha de registro no puede ser futura")
        LocalDate fechaRegistro,

        Boolean estado
) {}