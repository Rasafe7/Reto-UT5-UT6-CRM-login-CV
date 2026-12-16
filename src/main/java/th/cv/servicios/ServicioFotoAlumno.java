package th.cv.servicios;

import th.cv.entidades.Alumno;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Locale;

/**
 * Servicio que localiza la fotografía de un alumno a partir de su correo y su clase.
 */
@Service
public class ServicioFotoAlumno {

    private static final List<String> EXTENSIONES = List.of(".jpg", ".jpeg", ".png");

    private final Path directorioFotos;

    /**
     * Constructor con la ruta de la carpeta local donde el centro guarda las fotografías.
     *
     * @param rutaDirectorio ruta de la carpeta de fotografías
     */
    public ServicioFotoAlumno(
            @Value("${app.fotos.alumnos.directorio:fotos-alumnos}") String rutaDirectorio) {
        this.directorioFotos = Path.of(rutaDirectorio).toAbsolutePath().normalize();
    }

    /**
     * Busca la foto con el nombre anterior a la arroba dentro de la carpeta de su clase.
     *
     * @param alumno alumno cuya foto se busca
     * @return ruta web de la foto o la ruta guardada en el alumno si no se encuentra
     */
    public String obtenerRuta(Alumno alumno) {
        Path archivoFoto = obtenerArchivo(alumno);
        if (archivoFoto == null) {
            return obtenerRutaGuardada(alumno);
        }

        String rutaRelativa = directorioFotos.relativize(archivoFoto).toString().replace('\\', '/');
        return "/fotos-alumnos/" + rutaRelativa;
    }

    /** Devuelve el archivo local de la fotografía si existe. */
    public Path obtenerArchivo(Alumno alumno) {
        if (alumno == null || alumno.getCorreo() == null || alumno.getCurso() == null) {
            return null;
        }

        String curso = alumno.getCurso().trim().toUpperCase(Locale.ROOT);
        if (!curso.matches("[A-Z0-9_-]+")) {
            return null;
        }

        int posicionArroba = alumno.getCorreo().indexOf('@');
        if (posicionArroba <= 0) {
            return null;
        }

        String nombreFoto = alumno.getCorreo().substring(0, posicionArroba).toLowerCase(Locale.ROOT);
        if (!nombreFoto.matches("[a-z0-9]+(?:-[a-z0-9]+)*")) {
            return null;
        }

        Path carpetaCurso = directorioFotos.resolve(curso).normalize();
        if (!carpetaCurso.startsWith(directorioFotos)) {
            return null;
        }

        for (String extension : EXTENSIONES) {
            Path archivoFoto = carpetaCurso.resolve(nombreFoto + extension).normalize();
            if (archivoFoto.startsWith(carpetaCurso) && Files.isRegularFile(archivoFoto)) {
                return archivoFoto;
            }
        }

        return null;
    }

    /** Devuelve la ruta anterior guardada en la base de datos, si existe. */
    private String obtenerRutaGuardada(Alumno alumno) {
        if (alumno == null || alumno.getFoto() == null || alumno.getFoto().isBlank()) {
            return null;
        }
        return alumno.getFoto();
    }
}
