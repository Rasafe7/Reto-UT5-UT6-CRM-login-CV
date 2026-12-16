package th.cv.configuracion;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.nio.file.Path;

/** Configura el acceso web a la carpeta local de fotografías del alumnado. */
@Configuration
public class ConfiguracionFotos implements WebMvcConfigurer {

    private final Path directorioFotos;

    /**
     * Constructor con la ruta de la carpeta local de fotografías.
     *
     * @param rutaDirectorio ruta de la carpeta de fotografías
     */
    public ConfiguracionFotos(
            @Value("${app.fotos.alumnos.directorio:fotos-alumnos}") String rutaDirectorio) {
        this.directorioFotos = Path.of(rutaDirectorio).toAbsolutePath().normalize();
    }

    /** Registra la carpeta local para que el navegador pueda mostrar sus imágenes. */
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registro) {
        String ubicacion = directorioFotos.toUri().toString();
        if (!ubicacion.endsWith("/")) {
            ubicacion += "/";
        }
        registro.addResourceHandler("/fotos-alumnos/**").addResourceLocations(ubicacion);
    }
}
