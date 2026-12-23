package th.cv.excepciones;

public class ErrorPdfExcepcion extends RuntimeException {
    public ErrorPdfExcepcion(String mensaje) {
        super(mensaje);
    }

    public ErrorPdfExcepcion(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
