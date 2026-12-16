package th.cv.repositorios;

import th.cv.entidades.Curriculum;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/**
 * Repositorio para consultar y guardar currículums en la base de datos.
 */
public interface CurriculumRepository extends JpaRepository<Curriculum, Long> {

    /**
     * Busca el currículum asociado al identificador de un alumno.
     *
     * @param idAlumno identificador del alumno propietario
     * @return currículum encontrado, si existe
     */
    Optional<Curriculum> findByAlumno_IdAlumno(Long idAlumno);
}
