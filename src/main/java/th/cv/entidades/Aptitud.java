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

/**
 * Entidad JPA que representa una aptitud incluida en el currículum.
 */
@Entity
@Table(name = "competencias")
public class Aptitud {

    /** Identificador único de la aptitud, generado automáticamente. */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_aptitud")
    private Long id;

    /** Nombre de la aptitud. */
    @Column(name = "nombre", nullable = false, length = 100)
    private String nombre;

    /** Nivel del alumno en esta aptitud. */
    @Column(name = "nivel", length = 30)
    private String nivel;

    /** Currículum al que pertenece esta aptitud. */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_curriculum", nullable = false,
            foreignKey = @ForeignKey(name = "fk_aptitudes_curriculum"))
    private Curriculum curriculum;

    /** Constructor vacío requerido por JPA. */
    public Aptitud() {
    }

    /**
     * Crea una aptitud.
     *
     * @param nombre nombre de la aptitud
     */
    public Aptitud(String nombre) {
        this.nombre = nombre;
    }

    /** @return identificador de la aptitud */
    public Long getId() {
        return id;
    }

    /** @param id identificador de la aptitud */
    public void setId(Long id) {
        this.id = id;
    }

    /** @return nombre de la aptitud */
    public String getNombre() {
        return nombre;
    }

    /** @param nombre nombre de la aptitud */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /** @return nivel de la aptitud */
    public String getNivel() {
        return nivel;
    }

    /** @param nivel nivel de la aptitud */
    public void setNivel(String nivel) {
        this.nivel = nivel;
    }

    /** @return currículum propietario de la aptitud */
    public Curriculum getCurriculum() {
        return curriculum;
    }

    /** @param curriculum currículum propietario de la aptitud */
    public void setCurriculum(Curriculum curriculum) {
        this.curriculum = curriculum;
    }
}
