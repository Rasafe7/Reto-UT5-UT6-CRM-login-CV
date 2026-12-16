package th.cv.entidades;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.time.LocalDate;

/**
 * Entidad JPA que representa una experiencia laboral del currículum.
 */
@Entity
@Table(name = "experiencias")
public class Experiencia {

    /** Identificador único de la experiencia, generado automáticamente. */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_experiencia")
    private Long idExperiencia;

    /** Nombre o puesto de la experiencia laboral. */
    @Column(name = "nombre", nullable = false, length = 100)
    private String nombre;

    /** Empresa en la que se desarrolló el puesto. */
    @Column(name = "empresa", length = 120)
    private String empresa;

    /** Fecha de inicio de la experiencia laboral. */
    @Column(name = "fecha_inicio")
    private LocalDate fechaInicio;

    /** Fecha de finalización, vacía si el puesto continúa actualmente. */
    @Column(name = "fecha_fin")
    private LocalDate fechaFin;

    /** Indica si el alumno sigue trabajando en este puesto. */
    @Column(name = "trabajo_actual", nullable = false)
    private boolean trabajoActual;

    /** Descripción de las tareas o responsabilidades realizadas. */
    @Column(name = "descripcion", nullable = false, length = 255)
    private String descripcion;

    /** Currículum al que pertenece esta experiencia. */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_curriculum", nullable = false,
            foreignKey = @ForeignKey(name = "fk_experiencias_curriculum"))
    private Curriculum curriculum;

    /** Constructor vacío requerido por JPA. */
    public Experiencia() {
    }

    /**
     * Crea una experiencia laboral.
     *
     * @param nombre nombre o puesto de la experiencia
     * @param descripcion descripción de la experiencia
     */
    public Experiencia(String nombre, String descripcion) {
        this.nombre = nombre;
        this.descripcion = descripcion;
    }

    /** @return identificador de la experiencia */
    public Long getIdExperiencia() {
        return idExperiencia;
    }

    /** @param idExperiencia identificador de la experiencia */
    public void setIdExperiencia(Long idExperiencia) {
        this.idExperiencia = idExperiencia;
    }

    /** @return nombre o puesto de la experiencia */
    public String getNombre() {
        return nombre;
    }

    /** @param nombre nombre o puesto de la experiencia */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /** @return empresa en la que se desarrolló el puesto */
    public String getEmpresa() {
        return empresa;
    }

    /** @param empresa empresa en la que se desarrolló el puesto */
    public void setEmpresa(String empresa) {
        this.empresa = empresa;
    }

    /** @return fecha de inicio del puesto */
    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    /** @param fechaInicio fecha de inicio del puesto */
    public void setFechaInicio(LocalDate fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    /** @return fecha de finalización del puesto */
    public LocalDate getFechaFin() {
        return fechaFin;
    }

    /** @param fechaFin fecha de finalización del puesto */
    public void setFechaFin(LocalDate fechaFin) {
        this.fechaFin = fechaFin;
    }

    /** @return {@code true} si el alumno sigue en este puesto */
    public boolean isTrabajoActual() {
        return trabajoActual;
    }

    /** @param trabajoActual indica si el puesto continúa */
    public void setTrabajoActual(boolean trabajoActual) {
        this.trabajoActual = trabajoActual;
    }

    /** @return descripción de la experiencia */
    public String getDescripcion() {
        return descripcion;
    }

    /** @param descripcion descripción de la experiencia */
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    /** @return currículum propietario de la experiencia */
    public Curriculum getCurriculum() {
        return curriculum;
    }

    /** @param curriculum currículum propietario de la experiencia */
    public void setCurriculum(Curriculum curriculum) {
        this.curriculum = curriculum;
    }
}
