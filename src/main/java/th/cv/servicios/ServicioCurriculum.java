package th.cv.servicios;

import th.cv.entidades.Alumno;
import th.cv.entidades.Aptitud;
import th.cv.entidades.Curriculum;
import th.cv.entidades.Curso;
import th.cv.entidades.Experiencia;
import th.cv.entidades.Formacion;
import th.cv.entidades.Idioma;
import th.cv.excepciones.RecursoNoEncontradoExcepcion;
import th.cv.repositorios.AlumnoRepository;
import th.cv.repositorios.CurriculumRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Servicio para recuperar o crear el currículum de un alumno.
 */
@Service
public class ServicioCurriculum {

    private final AlumnoRepository alumnoRepository;
    private final CurriculumRepository curriculumRepository;

    /**
     * Constructor con inyección de los repositorios necesarios.
     *
     * @param alumnoRepository repositorio de alumnos
     * @param curriculumRepository repositorio de currículums
     */
    public ServicioCurriculum(AlumnoRepository alumnoRepository,
                              CurriculumRepository curriculumRepository) {
        this.alumnoRepository = alumnoRepository;
        this.curriculumRepository = curriculumRepository;
    }

    /**
     * Devuelve el currículum del alumno y lo crea si todavía no existe.
     *
     * @param idAlumno identificador del alumno
     * @return currículum asociado al alumno
     * @throws RecursoNoEncontradoExcepcion si no existe el alumno
     */
    @Transactional
    public Curriculum obtenerOCrear(Long idAlumno) {
        Curriculum curriculum = curriculumRepository.findByAlumno_IdAlumno(idAlumno)
                .orElseGet(() -> {
                    Alumno alumno = alumnoRepository.findById(idAlumno)
                            .orElseThrow(() -> new RecursoNoEncontradoExcepcion("No se encontró el alumno."));

                    Curriculum nuevoCurriculum = new Curriculum();
                    nuevoCurriculum.setAlumno(alumno);
                    return curriculumRepository.save(nuevoCurriculum);
                });

        // Carga las listas mientras la sesión de base de datos sigue abierta.
        curriculum.getFormaciones().size();
        curriculum.getExperiencias().size();
        curriculum.getCursos().size();
        curriculum.getAptitudes().size();
        curriculum.getIdiomas().size();
        return curriculum;
    }

    /** Guarda una experiencia nueva o actualiza una que ya pertenece al alumno. */
    @Transactional
    public void guardarExperiencia(Long idAlumno, Experiencia datos) {
        Curriculum curriculum = obtenerOCrear(idAlumno);
        if (datos.getIdExperiencia() == null) {
            curriculum.addExperiencia(datos);
            return;
        }

        Experiencia experiencia = curriculum.getExperiencias().stream()
                .filter(item -> item.getIdExperiencia().equals(datos.getIdExperiencia()))
                .findFirst()
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion("No se encontró la experiencia."));
        experiencia.setNombre(datos.getNombre());
        experiencia.setEmpresa(datos.getEmpresa());
        experiencia.setFechaInicio(datos.getFechaInicio());
        experiencia.setFechaFin(datos.getFechaFin());
        experiencia.setTrabajoActual(datos.isTrabajoActual());
        experiencia.setDescripcion(datos.getDescripcion());
    }

    /** Elimina una experiencia que pertenece al currículum del alumno. */
    @Transactional
    public void eliminarExperiencia(Long idAlumno, Long idExperiencia) {
        Curriculum curriculum = obtenerOCrear(idAlumno);
        Experiencia experiencia = curriculum.getExperiencias().stream()
                .filter(item -> item.getIdExperiencia().equals(idExperiencia))
                .findFirst()
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion("No se encontró la experiencia."));
        curriculum.removeExperiencia(experiencia);
    }

    /** Guarda una formación nueva o actualiza una que ya pertenece al alumno. */
    @Transactional
    public void guardarFormacion(Long idAlumno, Formacion datos) {
        Curriculum curriculum = obtenerOCrear(idAlumno);
        if (datos.getIdFormacion() == null) {
            curriculum.addFormacion(datos);
            return;
        }

        Formacion formacion = curriculum.getFormaciones().stream()
                .filter(item -> item.getIdFormacion().equals(datos.getIdFormacion()))
                .findFirst()
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion("No se encontró la formación."));
        formacion.setNombre(datos.getNombre());
        formacion.setCentro(datos.getCentro());
        formacion.setFechaInicio(datos.getFechaInicio());
        formacion.setFechaFin(datos.getFechaFin());
        formacion.setEnCurso(datos.isEnCurso());
        formacion.setDescripcion(datos.getDescripcion());
    }

    /** Elimina una formación que pertenece al currículum del alumno. */
    @Transactional
    public void eliminarFormacion(Long idAlumno, Long idFormacion) {
        Curriculum curriculum = obtenerOCrear(idAlumno);
        Formacion formacion = curriculum.getFormaciones().stream()
                .filter(item -> item.getIdFormacion().equals(idFormacion))
                .findFirst()
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion("No se encontró la formación."));
        curriculum.removeFormacion(formacion);
    }

    /** Guarda un curso nuevo o actualiza uno que ya pertenece al alumno. */
    @Transactional
    public void guardarCurso(Long idAlumno, Curso datos) {
        Curriculum curriculum = obtenerOCrear(idAlumno);
        if (datos.getIdCurso() == null) {
            curriculum.addCurso(datos);
            return;
        }

        Curso curso = curriculum.getCursos().stream()
                .filter(item -> item.getIdCurso().equals(datos.getIdCurso()))
                .findFirst()
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion("No se encontró el curso."));
        curso.setNombre(datos.getNombre());
        curso.setEntidadFormadora(datos.getEntidadFormadora());
        curso.setFechaObtencion(datos.getFechaObtencion());
        curso.setDuracionHoras(datos.getDuracionHoras());
    }

    /** Elimina un curso que pertenece al currículum del alumno. */
    @Transactional
    public void eliminarCurso(Long idAlumno, Long idCurso) {
        Curriculum curriculum = obtenerOCrear(idAlumno);
        Curso curso = curriculum.getCursos().stream()
                .filter(item -> item.getIdCurso().equals(idCurso))
                .findFirst()
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion("No se encontró el curso."));
        curriculum.removeCurso(curso);
    }

    /** Guarda una aptitud nueva o actualiza una que ya pertenece al alumno. */
    @Transactional
    public void guardarAptitud(Long idAlumno, Aptitud datos) {
        Curriculum curriculum = obtenerOCrear(idAlumno);
        if (datos.getId() == null) {
            curriculum.addAptitud(datos);
            return;
        }

        Aptitud aptitud = curriculum.getAptitudes().stream()
                .filter(item -> item.getId().equals(datos.getId()))
                .findFirst()
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion("No se encontró la aptitud."));
        aptitud.setNombre(datos.getNombre());
        aptitud.setNivel(datos.getNivel());
    }

    /** Elimina una aptitud que pertenece al currículum del alumno. */
    @Transactional
    public void eliminarAptitud(Long idAlumno, Long idAptitud) {
        Curriculum curriculum = obtenerOCrear(idAlumno);
        Aptitud aptitud = curriculum.getAptitudes().stream()
                .filter(item -> item.getId().equals(idAptitud))
                .findFirst()
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion("No se encontró la aptitud."));
        curriculum.removeAptitud(aptitud);
    }

    /** Guarda un idioma nuevo o actualiza uno que ya pertenece al alumno. */
    @Transactional
    public void guardarIdioma(Long idAlumno, Idioma datos) {
        Curriculum curriculum = obtenerOCrear(idAlumno);
        if (datos.getIdIdioma() == null) {
            curriculum.addIdioma(datos);
            return;
        }

        Idioma idioma = curriculum.getIdiomas().stream()
                .filter(item -> item.getIdIdioma().equals(datos.getIdIdioma()))
                .findFirst()
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion("No se encontró el idioma."));
        idioma.setNombre(datos.getNombre());
        idioma.setNivel(datos.getNivel());
    }

    /** Elimina un idioma que pertenece al currículum del alumno. */
    @Transactional
    public void eliminarIdioma(Long idAlumno, Long idIdioma) {
        Curriculum curriculum = obtenerOCrear(idAlumno);
        Idioma idioma = curriculum.getIdiomas().stream()
                .filter(item -> item.getIdIdioma().equals(idIdioma))
                .findFirst()
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion("No se encontró el idioma."));
        curriculum.removeIdioma(idioma);
    }
}
