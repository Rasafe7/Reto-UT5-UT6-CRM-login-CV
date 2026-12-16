package th.cv.servicios;

import th.cv.entidades.Alumno;
import th.cv.repositorios.AlumnoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Locale;
import java.util.Optional;

/**
 * Servicio que comprueba las credenciales de acceso del alumno.
 */
@Service
public class ServicioAutenticacion {

    private final AlumnoRepository alumnoRepository;

    /**
     * Constructor con inyección del repositorio de alumnos.
     *
     * @param alumnoRepository repositorio de alumnos
     */
    public ServicioAutenticacion(AlumnoRepository alumnoRepository) {
        this.alumnoRepository = alumnoRepository;
    }

    /**
     * Busca un alumno con el correo y la contraseña indicados.
     *
     * @param correo correo electrónico del alumno
     * @param contrasenia contraseña del alumno
     * @return alumno encontrado si las credenciales coinciden
     */
    @Transactional(readOnly = true)
    public Optional<Alumno> autenticar(String correo, String contrasenia) {
        if (correo == null || contrasenia == null) {
            return Optional.empty();
        }

        return alumnoRepository.findByCorreo(correo.trim().toLowerCase(Locale.ROOT))
                .filter(alumno -> contrasenia.equals(alumno.getContrasenia()));
    }
}
