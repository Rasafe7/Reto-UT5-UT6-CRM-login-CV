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
 * Entidad JPA que representa un idioma conocido por el alumno.
 */
@Entity
@Table(name = "idiomas")
public class Idioma {

    /** Identificador único del idioma, generado automáticamente. */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_idioma")
    private Long idIdioma;

    /** Nombre del idioma. */
    @Column(name = "nombre", nullable = false, length = 80)
    private String nombre;

    /** Nivel de conocimiento del idioma. */
    @Column(name = "nivel", length = 30)
    private String nivel;

    /** Currículum al que pertenece este idioma. */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_curriculum", nullable = false,
            foreignKey = @ForeignKey(name = "fk_idiomas_curriculum"))
    private Curriculum curriculum;

    /** Constructor vacío requerido por JPA. */
    public Idioma() {
    }

    /** @return identificador del idioma */
    public Long getIdIdioma() {
        return idIdioma;
    }

    /** @param idIdioma identificador del idioma */
    public void setIdIdioma(Long idIdioma) {
        this.idIdioma = idIdioma;
    }

    /** @return nombre del idioma */
    public String getNombre() {
        return nombre;
    }

    /** @param nombre nombre del idioma */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /** @return nivel de conocimiento del idioma */
    public String getNivel() {
        return nivel;
    }

    /** @param nivel nivel de conocimiento del idioma */
    public void setNivel(String nivel) {
        this.nivel = nivel;
    }

    /** @return currículum propietario del idioma */
    public Curriculum getCurriculum() {
        return curriculum;
    }

    /** @param curriculum currículum propietario del idioma */
    public void setCurriculum(Curriculum curriculum) {
        this.curriculum = curriculum;
    }
}
