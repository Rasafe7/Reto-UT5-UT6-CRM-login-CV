package th.cv.controladores;

import th.cv.entidades.Alumno;
import th.cv.servicios.ServicioAutenticacion;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * Controlador que muestra el formulario de acceso y gestiona la sesión.
 */
@Controller
public class ControladorAutenticacion {

    private final ServicioAutenticacion servicioAutenticacion;

    /**
     * Constructor con inyección del servicio de autenticación.
     *
     * @param servicioAutenticacion servicio que comprueba las credenciales
     */
    public ControladorAutenticacion(ServicioAutenticacion servicioAutenticacion) {
        this.servicioAutenticacion = servicioAutenticacion;
    }

    /** Muestra el formulario de acceso. */
    @GetMapping({"/", "/login"})
    public String mostrarLogin(HttpSession sesion) {
        if (sesion.getAttribute("idAlumno") != null) {
            return "redirect:/cv";
        }
        return "login";
    }

    /** Procesa el formulario de acceso y guarda el alumno en la sesión. */
    @PostMapping("/login")
    public String procesarLogin(@RequestParam("correo") String correo,
                                @RequestParam("contrasenia") String contrasenia,
                                HttpSession sesion,
                                Model modelo) {
        return servicioAutenticacion.autenticar(correo, contrasenia)
                .map(alumno -> iniciarSesion(alumno, sesion))
                .orElseGet(() -> {
                    modelo.addAttribute("error", "El correo o la contraseña no son correctos.");
                    modelo.addAttribute("correo", correo);
                    return "login";
                });
    }

    /** Finaliza la sesión actual. */
    @PostMapping("/logout")
    public String cerrarSesion(HttpSession sesion) {
        sesion.invalidate();
        return "redirect:/login";
    }

    private String iniciarSesion(Alumno alumno, HttpSession sesion) {
        sesion.setAttribute("idAlumno", alumno.getIdAlumno());
        sesion.setAttribute("nombreAlumno", alumno.getNombre());
        return "redirect:/cv";
    }
}
