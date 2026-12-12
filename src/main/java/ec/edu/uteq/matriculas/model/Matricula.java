package ec.edu.uteq.matriculas.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "matriculas")
public class Matricula {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, length = 15)
    private String codigo;

    @Column(nullable = false, length = 10)
    private String cedula;

    @Column(nullable = false, length = 100)
    private String estudiante;

    @Column(nullable = false, length = 80)
    private String carrera;

    @Column(name = "periodo_academico", nullable = false, length = 15)
    private String periodoAcademico;

    @Column(nullable = false)
    private Integer semestre;

    @Column(name = "creditos_inscritos", nullable = false)
    private Integer creditosInscritos;

    @Column(name = "valor_arancel", nullable = false, precision = 10, scale = 2)
    private BigDecimal valorArancel;

    @Column(name = "fecha_registro", nullable = false)
    private LocalDate fechaRegistro;

    @Column(nullable = false)
    private Boolean estado;

    public Matricula() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public String getCedula() { return cedula; }
    public void setCedula(String cedula) { this.cedula = cedula; }
    public String getEstudiante() { return estudiante; }
    public void setEstudiante(String estudiante) { this.estudiante = estudiante; }
    public String getCarrera() { return carrera; }
    public void setCarrera(String carrera) { this.carrera = carrera; }
    public String getPeriodoAcademico() { return periodoAcademico; }
    public void setPeriodoAcademico(String periodoAcademico) { this.periodoAcademico = periodoAcademico; }
    public Integer getSemestre() { return semestre; }
    public void setSemestre(Integer semestre) { this.semestre = semestre; }
    public Integer getCreditosInscritos() { return creditosInscritos; }
    public void setCreditosInscritos(Integer creditosInscritos) { this.creditosInscritos = creditosInscritos; }
    public BigDecimal getValorArancel() { return valorArancel; }
    public void setValorArancel(BigDecimal valorArancel) { this.valorArancel = valorArancel; }
    public LocalDate getFechaRegistro() { return fechaRegistro; }
    public void setFechaRegistro(LocalDate fechaRegistro) { this.fechaRegistro = fechaRegistro; }
    public Boolean getEstado() { return estado; }
    public void setEstado(Boolean estado) { this.estado = estado; }
}
