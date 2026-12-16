package th.cv.repositorios;

import th.cv.entidades.Alumno;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/**
 * Repositorio para consultar y guardar alumnos en la base de datos.
 */
public interface AlumnoRepository extends JpaRepository<Alumno, Long> {

    /**
     * Busca al alumno que utiliza el correo indicado para iniciar sesión.
     *
     * @param correo correo electrónico de acceso
     * @return alumno encontrado, si existe
     */
    Optional<Alumno> findByCorreo(String correo);
}
