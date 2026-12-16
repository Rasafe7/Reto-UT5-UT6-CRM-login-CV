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
 * Entidad JPA que representa una formación académica del currículum.
 */
@Entity
@Table(name = "formaciones")
public class Formacion {

    /** Identificador único de la formación, generado automáticamente. */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_formacion")
    private Long idFormacion;

    /** Nombre del título o formación académica. */
    @Column(name = "nombre", nullable = false, length = 100)
    private String nombre;

    /** Centro educativo o institución donde se cursó la formación. */
    @Column(name = "centro", length = 120)
    private String centro;

    /** Fecha de inicio de los estudios. */
    @Column(name = "fecha_inicio")
    private LocalDate fechaInicio;

    /** Fecha de finalización de los estudios. */
    @Column(name = "fecha_fin")
    private LocalDate fechaFin;

    /** Indica si la formación todavía está en curso. */
    @Column(name = "en_curso", nullable = false)
    private boolean enCurso;

    /** Descripción del centro o de los estudios realizados. */
    @Column(name = "descripcion", nullable = false, length = 255)
    private String descripcion;

    /** Currículum al que pertenece esta formación. */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_curriculum", nullable = false,
            foreignKey = @ForeignKey(name = "fk_formaciones_curriculum"))
    private Curriculum curriculum;

    /** Constructor vacío requerido por JPA. */
    public Formacion() {
    }

    /**
     * Crea una formación académica.
     *
     * @param nombre nombre del título o formación
     * @param descripcion descripción del centro o de los estudios
     */
    public Formacion(String nombre, String descripcion) {
        this.nombre = nombre;
        this.descripcion = descripcion;
    }

    /** @return identificador de la formación */
    public Long getIdFormacion() {
        return idFormacion;
    }

    /** @param idFormacion identificador de la formación */
    public void setIdFormacion(Long idFormacion) {
        this.idFormacion = idFormacion;
    }

    /** @return nombre del título o formación */
    public String getNombre() {
        return nombre;
    }

    /** @param nombre nombre del título o formación */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /** @return centro educativo o institución */
    public String getCentro() {
        return centro;
    }

    /** @param centro centro educativo o institución */
    public void setCentro(String centro) {
        this.centro = centro;
    }

    /** @return fecha de inicio de los estudios */
    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    /** @param fechaInicio fecha de inicio de los estudios */
    public void setFechaInicio(LocalDate fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    /** @return fecha de finalización de los estudios */
    public LocalDate getFechaFin() {
        return fechaFin;
    }

    /** @param fechaFin fecha de finalización de los estudios */
    public void setFechaFin(LocalDate fechaFin) {
        this.fechaFin = fechaFin;
    }

    /** @return {@code true} si los estudios continúan actualmente */
    public boolean isEnCurso() {
        return enCurso;
    }

    /** @param enCurso indica si los estudios continúan actualmente */
    public void setEnCurso(boolean enCurso) {
        this.enCurso = enCurso;
    }

    /** @return descripción de los estudios */
    public String getDescripcion() {
        return descripcion;
    }

    /** @param descripcion descripción de los estudios */
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    /** @return currículum propietario de la formación */
    public Curriculum getCurriculum() {
        return curriculum;
    }

    /** @param curriculum currículum propietario de la formación */
    public void setCurriculum(Curriculum curriculum) {
        this.curriculum = curriculum;
    }
}
