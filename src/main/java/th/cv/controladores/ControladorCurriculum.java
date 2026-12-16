package th.cv.controladores;

import th.cv.entidades.Aptitud;
import th.cv.entidades.Alumno;
import th.cv.entidades.Curriculum;
import th.cv.entidades.Curso;
import th.cv.entidades.Experiencia;
import th.cv.entidades.Formacion;
import th.cv.entidades.Idioma;
import th.cv.servicios.ServicioPdfCurriculum;
import th.cv.servicios.ServicioCurriculum;
import th.cv.servicios.ServicioFotoAlumno;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Controlador que muestra el currículum del alumno conectado.
 */
@Controller
@RequestMapping("/cv")
public class ControladorCurriculum {

    private static final Set<String> SECCIONES = Set.of(
            "datos", "estudios", "experiencia", "cursos", "competencias", "idiomas", "vista-previa");
    private static final List<Map<String, String>> PASOS_CREACION = List.of(
            Map.of("seccion", "estudios", "titulo", "Estudios"),
            Map.of("seccion", "experiencia", "titulo", "Experiencia"),
            Map.of("seccion", "cursos", "titulo", "Cursos"),
            Map.of("seccion", "competencias", "titulo", "Competencias"),
            Map.of("seccion", "idiomas", "titulo", "Idiomas"),
            Map.of("seccion", "vista-previa", "titulo", "Vista previa"));

    private final ServicioCurriculum servicioCurriculum;
    private final ServicioPdfCurriculum servicioPdfCurriculum;
    private final ServicioFotoAlumno servicioFotoAlumno;

    /**
     * Constructor con inyección de los servicios del currículum.
     *
     * @param servicioCurriculum servicio que recupera el currículum
     * @param servicioPdfCurriculum servicio que genera el documento PDF
     * @param servicioFotoAlumno servicio que localiza la fotografía del alumno
     */
    public ControladorCurriculum(ServicioCurriculum servicioCurriculum,
                                 ServicioPdfCurriculum servicioPdfCurriculum,
                                 ServicioFotoAlumno servicioFotoAlumno) {
        this.servicioCurriculum = servicioCurriculum;
        this.servicioPdfCurriculum = servicioPdfCurriculum;
        this.servicioFotoAlumno = servicioFotoAlumno;
    }

    /** Muestra la pestaña seleccionada del currículum del alumno conectado. */
    @GetMapping
    public String mostrarCurriculum(@RequestParam(defaultValue = "datos") String seccion,
                                    @RequestParam(defaultValue = "false") boolean modoCreacion,
                                    HttpSession sesion,
                                    Model modelo) {
        Long idAlumno = (Long) sesion.getAttribute("idAlumno");
        if (idAlumno == null) {
            return "redirect:/login";
        }

        Curriculum curriculum = servicioCurriculum.obtenerOCrear(idAlumno);
        Alumno alumno = curriculum.getAlumno();
        String fotoAlumno = servicioFotoAlumno.obtenerRuta(alumno);
        String seccionActual = SECCIONES.contains(seccion) ? seccion : "datos";
        int indicePaso = -1;
        for (int i = 0; i < PASOS_CREACION.size(); i++) {
            if (PASOS_CREACION.get(i).get("seccion").equals(seccionActual)) {
                indicePaso = i;
                break;
            }
        }
        boolean mostrarAsistente = modoCreacion && indicePaso >= 0;
        sesion.setAttribute("modoCreacion", mostrarAsistente);
        modelo.addAttribute("alumno", alumno);
        modelo.addAttribute("fotoAlumno", fotoAlumno);
        modelo.addAttribute("curriculum", curriculum);
        modelo.addAttribute("seccion", seccionActual);
        modelo.addAttribute("modoCreacion", mostrarAsistente);
        if (mostrarAsistente) {
            modelo.addAttribute("pasosCreacion", PASOS_CREACION);
            modelo.addAttribute("pasoActual", indicePaso + 1);
            modelo.addAttribute("seccionAnterior", indicePaso == 0
                    ? "datos" : PASOS_CREACION.get(indicePaso - 1).get("seccion"));
            modelo.addAttribute("tituloAnterior", indicePaso == 0
                    ? "Datos personales" : PASOS_CREACION.get(indicePaso - 1).get("titulo"));
            modelo.addAttribute("seccionSiguiente", indicePaso + 1 == PASOS_CREACION.size()
                    ? null : PASOS_CREACION.get(indicePaso + 1).get("seccion"));
            modelo.addAttribute("tituloSiguiente", indicePaso + 1 == PASOS_CREACION.size()
                    ? null : PASOS_CREACION.get(indicePaso + 1).get("titulo"));
        }
        modelo.addAttribute("nuevaExperiencia", new Experiencia());
        modelo.addAttribute("nuevaFormacion", new Formacion());
        modelo.addAttribute("nuevoCurso", new Curso());
        modelo.addAttribute("nuevaAptitud", new Aptitud());
        modelo.addAttribute("nuevoIdioma", new Idioma());
        return "curriculum";
    }

    /** Descarga el currículum del alumno en formato PDF. */
    @GetMapping("/descargar")
    public ResponseEntity<byte[]> descargarPdf(HttpSession sesion) {
        Long idAlumno = obtenerIdAlumno(sesion);
        if (idAlumno == null) {
            return ResponseEntity.status(HttpStatus.FOUND)
                    .header(HttpHeaders.LOCATION, "/login")
                    .build();
        }

        byte[] pdf = servicioPdfCurriculum.generarPdf(idAlumno);
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_PDF)
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=curriculum.pdf")
                .body(pdf);
    }

    /** Guarda una experiencia nueva o los cambios de una existente. */
    @PostMapping("/experiencia/guardar")
    public String guardarExperiencia(@ModelAttribute Experiencia experiencia,
                                     HttpSession sesion) {
        Long idAlumno = obtenerIdAlumno(sesion);
        if (idAlumno == null) {
            return "redirect:/login";
        }
        servicioCurriculum.guardarExperiencia(idAlumno, experiencia);
        return redireccionar("experiencia", sesion);
    }

    /** Elimina una experiencia del currículum. */
    @PostMapping("/experiencia/eliminar")
    public String eliminarExperiencia(@RequestParam("id") Long id,
                                      HttpSession sesion) {
        Long idAlumno = obtenerIdAlumno(sesion);
        if (idAlumno == null) {
            return "redirect:/login";
        }
        servicioCurriculum.eliminarExperiencia(idAlumno, id);
        return redireccionar("experiencia", sesion);
    }

    /** Guarda una formación nueva o los cambios de una existente. */
    @PostMapping("/estudios/guardar")
    public String guardarFormacion(@ModelAttribute Formacion formacion,
                                   HttpSession sesion) {
        Long idAlumno = obtenerIdAlumno(sesion);
        if (idAlumno == null) {
            return "redirect:/login";
        }
        servicioCurriculum.guardarFormacion(idAlumno, formacion);
        return redireccionar("estudios", sesion);
    }

    /** Elimina una formación del currículum. */
    @PostMapping("/estudios/eliminar")
    public String eliminarFormacion(@RequestParam("id") Long id,
                                    HttpSession sesion) {
        Long idAlumno = obtenerIdAlumno(sesion);
        if (idAlumno == null) {
            return "redirect:/login";
        }
        servicioCurriculum.eliminarFormacion(idAlumno, id);
        return redireccionar("estudios", sesion);
    }

    /** Guarda un curso nuevo o los cambios de uno existente. */
    @PostMapping("/cursos/guardar")
    public String guardarCurso(@ModelAttribute Curso curso,
                               HttpSession sesion) {
        Long idAlumno = obtenerIdAlumno(sesion);
        if (idAlumno == null) {
            return "redirect:/login";
        }
        servicioCurriculum.guardarCurso(idAlumno, curso);
        return redireccionar("cursos", sesion);
    }

    /** Elimina un curso del currículum. */
    @PostMapping("/cursos/eliminar")
    public String eliminarCurso(@RequestParam("id") Long id,
                                HttpSession sesion) {
        Long idAlumno = obtenerIdAlumno(sesion);
        if (idAlumno == null) {
            return "redirect:/login";
        }
        servicioCurriculum.eliminarCurso(idAlumno, id);
        return redireccionar("cursos", sesion);
    }

    /** Guarda una aptitud nueva o los cambios de una existente. */
    @PostMapping("/competencias/guardar")
    public String guardarAptitud(@ModelAttribute Aptitud aptitud,
                                 HttpSession sesion) {
        Long idAlumno = obtenerIdAlumno(sesion);
        if (idAlumno == null) {
            return "redirect:/login";
        }
        servicioCurriculum.guardarAptitud(idAlumno, aptitud);
        return redireccionar("competencias", sesion);
    }

    /** Elimina una aptitud del currículum. */
    @PostMapping("/competencias/eliminar")
    public String eliminarAptitud(@RequestParam("id") Long id,
                                  HttpSession sesion) {
        Long idAlumno = obtenerIdAlumno(sesion);
        if (idAlumno == null) {
            return "redirect:/login";
        }
        servicioCurriculum.eliminarAptitud(idAlumno, id);
        return redireccionar("competencias", sesion);
    }

    /** Guarda un idioma nuevo o los cambios de uno existente. */
    @PostMapping("/idiomas/guardar")
    public String guardarIdioma(@ModelAttribute Idioma idioma,
                                HttpSession sesion) {
        Long idAlumno = obtenerIdAlumno(sesion);
        if (idAlumno == null) {
            return "redirect:/login";
        }
        servicioCurriculum.guardarIdioma(idAlumno, idioma);
        return redireccionar("idiomas", sesion);
    }

    /** Elimina un idioma del currículum. */
    @PostMapping("/idiomas/eliminar")
    public String eliminarIdioma(@RequestParam("id") Long id,
                                 HttpSession sesion) {
        Long idAlumno = obtenerIdAlumno(sesion);
        if (idAlumno == null) {
            return "redirect:/login";
        }
        servicioCurriculum.eliminarIdioma(idAlumno, id);
        return redireccionar("idiomas", sesion);
    }

    /** Mantiene el asistente activo después de guardar o eliminar información. */
    private String redireccionar(String seccion, HttpSession sesion) {
        String destino = "redirect:/cv?seccion=" + seccion;
        return Boolean.TRUE.equals(sesion.getAttribute("modoCreacion"))
                ? destino + "&modoCreacion=true" : destino;
    }

    private Long obtenerIdAlumno(HttpSession sesion) {
        return (Long) sesion.getAttribute("idAlumno");
    }
}
