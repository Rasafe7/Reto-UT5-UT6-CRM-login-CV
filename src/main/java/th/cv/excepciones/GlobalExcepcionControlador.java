package th.cv.excepciones;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@ControllerAdvice
public class GlobalExcepcionControlador {

    @ExceptionHandler(CredencialesInvalidasExcepcion.class)
    public String manejarCredencialesInvalidas(CredencialesInvalidasExcepcion ex,
                                                 RedirectAttributes redirectAttributes) {
        redirectAttributes.addFlashAttribute("error", ex.getMessage());
        return "redirect:/login";
    }

    @ExceptionHandler(RecursoNoEncontradoExcepcion.class)
    public String manejarRecursoNoEncontrado(RecursoNoEncontradoExcepcion ex,
                                             RedirectAttributes redirectAttributes) {
        redirectAttributes.addFlashAttribute("error", ex.getMessage());
        return "redirect:/cv";
    }

    @ExceptionHandler(ErrorPdfExcepcion.class)
    public String manejarErrorPdf(ErrorPdfExcepcion ex,
                                  RedirectAttributes redirectAttributes) {
        redirectAttributes.addFlashAttribute("error", ex.getMessage());
        return "redirect:/cv?seccion=vista-previa";
    }

    @ExceptionHandler(Exception.class)
    public String manejarErrorGeneral(Exception ex,
                                      RedirectAttributes redirectAttributes) {
        redirectAttributes.addFlashAttribute("error", "Ha ocurrido un error inesperado. Inténtalo de nuevo.");
        return "redirect:/cv";
    }
}
