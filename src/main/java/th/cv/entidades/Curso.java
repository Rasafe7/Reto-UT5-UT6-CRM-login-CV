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
 * Entidad JPA que representa un curso o certificado del currículum.
 */
@Entity
@Table(name = "cursos")
public class Curso {

    /** Identificador único del curso, generado automáticamente. */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_curso")
    private Long idCurso;

    /** Nombre del curso o certificado. */
    @Column(name = "nombre", nullable = false, length = 120)
    private String nombre;

    /** Centro o entidad que impartió el curso. */
    @Column(name = "entidad_formadora", length = 120)
    private String entidadFormadora;

    /** Fecha en la que se obtuvo el curso o certificado. */
    @Column(name = "fecha_obtencion")
    private LocalDate fechaObtencion;

    /** Duración del curso expresada en horas. */
    @Column(name = "duracion_horas")
    private Integer duracionHoras;

    /** Currículum al que pertenece este curso. */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_curriculum", nullable = false,
            foreignKey = @ForeignKey(name = "fk_cursos_curriculum"))
    private Curriculum curriculum;

    /** Constructor vacío requerido por JPA. */
    public Curso() {
    }

    /** @return identificador del curso */
    public Long getIdCurso() {
        return idCurso;
    }

    /** @param idCurso identificador del curso */
    public void setIdCurso(Long idCurso) {
        this.idCurso = idCurso;
    }

    /** @return nombre del curso o certificado */
    public String getNombre() {
        return nombre;
    }

    /** @param nombre nombre del curso o certificado */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /** @return entidad formadora */
    public String getEntidadFormadora() {
        return entidadFormadora;
    }

    /** @param entidadFormadora centro o entidad que impartió el curso */
    public void setEntidadFormadora(String entidadFormadora) {
        this.entidadFormadora = entidadFormadora;
    }

    /** @return fecha de obtención del certificado */
    public LocalDate getFechaObtencion() {
        return fechaObtencion;
    }

    /** @param fechaObtencion fecha de obtención del certificado */
    public void setFechaObtencion(LocalDate fechaObtencion) {
        this.fechaObtencion = fechaObtencion;
    }

    /** @return duración del curso en horas */
    public Integer getDuracionHoras() {
        return duracionHoras;
    }

    /** @param duracionHoras duración del curso en horas */
    public void setDuracionHoras(Integer duracionHoras) {
        this.duracionHoras = duracionHoras;
    }

    /** @return currículum propietario del curso */
    public Curriculum getCurriculum() {
        return curriculum;
    }

    /** @param curriculum currículum propietario del curso */
    public void setCurriculum(Curriculum curriculum) {
        this.curriculum = curriculum;
    }
}
