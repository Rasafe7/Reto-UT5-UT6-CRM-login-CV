package th.cv.entidades;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

import java.util.ArrayList;
import java.util.List;

/**
 * Entidad JPA que representa el currículum de un alumno.
 *
 * Cada currículum pertenece a un único alumno y agrupa sus aptitudes,
 * experiencias, formaciones, cursos e idiomas.
 */
@Entity
@Table(name = "curriculums")
public class Curriculum {

    /** Identificador único del currículum, generado automáticamente. */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Alumno propietario del currículum. */
    @OneToOne(fetch = FetchType.LAZY, cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinColumn(name = "id_alumno", nullable = false, unique = true,
            foreignKey = @ForeignKey(name = "fk_curriculums_alumno"))
    private Alumno alumno;

    /** Aptitudes incluidas en el currículum. */
    @OneToMany(mappedBy = "curriculum", fetch = FetchType.LAZY,
            cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Aptitud> aptitudes = new ArrayList<>();

    /** Experiencias laborales incluidas en el currículum. */
    @OneToMany(mappedBy = "curriculum", fetch = FetchType.LAZY,
            cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Experiencia> experiencias = new ArrayList<>();

    /** Formaciones académicas incluidas en el currículum. */
    @OneToMany(mappedBy = "curriculum", fetch = FetchType.LAZY,
            cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Formacion> formaciones = new ArrayList<>();

    /** Cursos y certificaciones incluidos en el currículum. */
    @OneToMany(mappedBy = "curriculum", fetch = FetchType.LAZY,
            cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Curso> cursos = new ArrayList<>();

    /** Idiomas incluidos en el currículum. */
    @OneToMany(mappedBy = "curriculum", fetch = FetchType.LAZY,
            cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Idioma> idiomas = new ArrayList<>();

    /** Constructor vacío requerido por JPA. */
    public Curriculum() {
    }

    /** @return identificador del currículum */
    public Long getId() {
        return id;
    }

    /** @param id identificador del currículum */
    public void setId(Long id) {
        this.id = id;
    }

    /** @return alumno propietario del currículum */
    public Alumno getAlumno() {
        return alumno;
    }

    /** @param alumno alumno propietario del currículum */
    public void setAlumno(Alumno alumno) {
        if (this.alumno == alumno) {
            return;
        }

        Alumno alumnoAnterior = this.alumno;
        this.alumno = alumno;

        if (alumnoAnterior != null && alumnoAnterior.getCurriculum() == this) {
            alumnoAnterior.setCurriculum(null);
        }
        if (alumno != null && alumno.getCurriculum() != this) {
            alumno.setCurriculum(this);
        }
    }

    /** @return lista de aptitudes del currículum */
    public List<Aptitud> getAptitudes() {
        return aptitudes;
    }

    /**
     * Añade una aptitud y actualiza la relación con este currículum.
     *
     * @param aptitud aptitud que se va a añadir
     */
    public void addAptitud(Aptitud aptitud) {
        aptitudes.add(aptitud);
        aptitud.setCurriculum(this);
    }

    /**
     * Elimina una aptitud y desvincula su currículum.
     *
     * @param aptitud aptitud que se va a eliminar
     */
    public void removeAptitud(Aptitud aptitud) {
        if (aptitudes.remove(aptitud)) {
            aptitud.setCurriculum(null);
        }
    }

    /** @return lista de experiencias laborales del currículum */
    public List<Experiencia> getExperiencias() {
        return experiencias;
    }

    /**
     * Añade una experiencia y actualiza la relación con este currículum.
     *
     * @param experiencia experiencia que se va a añadir
     */
    public void addExperiencia(Experiencia experiencia) {
        experiencias.add(experiencia);
        experiencia.setCurriculum(this);
    }

    /**
     * Elimina una experiencia y desvincula su currículum.
     *
     * @param experiencia experiencia que se va a eliminar
     */
    public void removeExperiencia(Experiencia experiencia) {
        if (experiencias.remove(experiencia)) {
            experiencia.setCurriculum(null);
        }
    }

    /** @return lista de formaciones académicas del currículum */
    public List<Formacion> getFormaciones() {
        return formaciones;
    }

    /**
     * Añade una formación y actualiza la relación con este currículum.
     *
     * @param formacion formación que se va a añadir
     */
    public void addFormacion(Formacion formacion) {
        formaciones.add(formacion);
        formacion.setCurriculum(this);
    }

    /**
     * Elimina una formación y desvincula su currículum.
     *
     * @param formacion formación que se va a eliminar
     */
    public void removeFormacion(Formacion formacion) {
        if (formaciones.remove(formacion)) {
            formacion.setCurriculum(null);
        }
    }

    /** @return lista de cursos del currículum */
    public List<Curso> getCursos() {
        return cursos;
    }

    /** Añade un curso y actualiza la relación con este currículum. */
    public void addCurso(Curso curso) {
        cursos.add(curso);
        curso.setCurriculum(this);
    }

    /** Elimina un curso del currículum. */
    public void removeCurso(Curso curso) {
        if (cursos.remove(curso)) {
            curso.setCurriculum(null);
        }
    }

    /** @return lista de idiomas del currículum */
    public List<Idioma> getIdiomas() {
        return idiomas;
    }

    /** Añade un idioma y actualiza la relación con este currículum. */
    public void addIdioma(Idioma idioma) {
        idiomas.add(idioma);
        idioma.setCurriculum(this);
    }

    /** Elimina un idioma del currículum. */
    public void removeIdioma(Idioma idioma) {
        if (idiomas.remove(idioma)) {
            idioma.setCurriculum(null);
        }
    }
}
