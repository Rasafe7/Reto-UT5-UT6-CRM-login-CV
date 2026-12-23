package th.cv.servicios;

import th.cv.entidades.Alumno;
import th.cv.entidades.Aptitud;
import th.cv.entidades.Curriculum;
import th.cv.entidades.Curso;
import th.cv.entidades.Experiencia;
import th.cv.entidades.Formacion;
import th.cv.entidades.Idioma;
import th.cv.excepciones.ErrorPdfExcepcion;
import th.cv.excepciones.RecursoNoEncontradoExcepcion;
import th.cv.repositorios.CurriculumRepository;
import org.openpdf.text.Document;
import org.openpdf.text.DocumentException;
import org.openpdf.text.Element;
import org.openpdf.text.Font;
import org.openpdf.text.Image;
import org.openpdf.text.PageSize;
import org.openpdf.text.Paragraph;
import org.openpdf.text.Phrase;
import org.openpdf.text.Rectangle;
import org.openpdf.text.pdf.PdfPCell;
import org.openpdf.text.pdf.PdfPCellEvent;
import org.openpdf.text.pdf.PdfContentByte;
import org.openpdf.text.pdf.PdfPTable;
import org.openpdf.text.pdf.PdfWriter;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.awt.Color;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Servicio que genera un documento PDF con los datos del currículum.
 */
@Service
public class ServicioPdfCurriculum {

    private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final Color AZUL_OSCURO = new Color(18, 38, 63);
    private static final Color AZUL = new Color(20, 93, 160);
    private static final Color AZUL_CLARO = new Color(224, 237, 248);
    private static final Color FONDO_CLARO = new Color(242, 246, 250);
    private static final Color GRIS = new Color(91, 108, 126);
    private static final Color GRIS_CLARO = new Color(214, 224, 234);
    private static final Color BLANCO = new Color(255, 255, 255);

    private final CurriculumRepository curriculumRepository;
    private final ServicioFotoAlumno servicioFotoAlumno;

    /**
     * Constructor con inyección del repositorio de currículums.
     *
     * @param curriculumRepository repositorio de currículums
     * @param servicioFotoAlumno servicio que localiza la fotografía del alumno
     */
    public ServicioPdfCurriculum(CurriculumRepository curriculumRepository,
                                 ServicioFotoAlumno servicioFotoAlumno) {
        this.curriculumRepository = curriculumRepository;
        this.servicioFotoAlumno = servicioFotoAlumno;
    }

    /**
     * Genera un PDF con las secciones guardadas del currículum.
     *
     * @param idAlumno identificador del alumno propietario
     * @return contenido del documento PDF
     */
    @Transactional(readOnly = true)
    public byte[] generarPdf(Long idAlumno) {
        Curriculum curriculum = curriculumRepository.findByAlumno_IdAlumno(idAlumno)
                .orElseThrow(() -> new RecursoNoEncontradoExcepcion("El alumno todavía no tiene un currículum."));

        ByteArrayOutputStream salida = new ByteArrayOutputStream();
        try (Document documento = new Document(PageSize.A4, 42, 42, 38, 38)) {
            PdfWriter.getInstance(documento, salida);
            documento.open();

            Font titulo = new Font(Font.HELVETICA, 23, Font.BOLD, BLANCO);
            Font etiquetaCabecera = new Font(Font.HELVETICA, 9, Font.BOLD, AZUL_CLARO);
            Font iniciales = new Font(Font.HELVETICA, 23, Font.BOLD, BLANCO);
            Font tituloSeccion = new Font(Font.HELVETICA, 12, Font.BOLD, AZUL_OSCURO);
            Font tituloEntrada = new Font(Font.HELVETICA, 11, Font.BOLD, AZUL_OSCURO);
            Font metadatos = new Font(Font.HELVETICA, 9, Font.NORMAL, GRIS);
            Font texto = new Font(Font.HELVETICA, 10, Font.NORMAL, AZUL_OSCURO);
            Font etiquetaContacto = new Font(Font.HELVETICA, 8, Font.BOLD, GRIS);
            Font valorContacto = new Font(Font.HELVETICA, 9, Font.NORMAL, AZUL_OSCURO);

            Alumno alumno = curriculum.getAlumno();
            agregarCabecera(documento, alumno, titulo, etiquetaCabecera, iniciales);
            agregarContacto(documento, alumno, etiquetaContacto, valorContacto);

            if (!curriculum.getFormaciones().isEmpty()) {
                agregarSeccion(documento, "FORMACIÓN ACADÉMICA", tituloSeccion);
                agregarFormaciones(documento, curriculum.getFormaciones(), tituloEntrada, metadatos, texto);
            }
            if (!curriculum.getExperiencias().isEmpty()) {
                agregarSeccion(documento, "EXPERIENCIA PROFESIONAL", tituloSeccion);
                agregarExperiencias(documento, curriculum.getExperiencias(), tituloEntrada, metadatos, texto);
            }
            if (!curriculum.getCursos().isEmpty()) {
                agregarSeccion(documento, "CURSOS Y CERTIFICACIONES", tituloSeccion);
                agregarCursos(documento, curriculum.getCursos(), tituloEntrada, metadatos);
            }
            if (!curriculum.getAptitudes().isEmpty()) {
                agregarSeccion(documento, "COMPETENCIAS", tituloSeccion);
                agregarAptitudes(documento, curriculum.getAptitudes(), tituloEntrada, metadatos);
            }
            if (!curriculum.getIdiomas().isEmpty()) {
                agregarSeccion(documento, "IDIOMAS", tituloSeccion);
                agregarIdiomas(documento, curriculum.getIdiomas(), tituloEntrada, metadatos);
            }

            if (curriculum.getFormaciones().isEmpty()
                    && curriculum.getExperiencias().isEmpty()
                    && curriculum.getCursos().isEmpty()
                    && curriculum.getAptitudes().isEmpty()
                    && curriculum.getIdiomas().isEmpty()) {
                Paragraph vacio = new Paragraph(
                        "Todavía no se ha añadido información académica o profesional.", metadatos);
                vacio.setSpacingBefore(20);
                documento.add(vacio);
            }
        } catch (DocumentException | IOException excepcion) {
            throw new ErrorPdfExcepcion("No se pudo generar el PDF del currículum.", excepcion);
        }

        return salida.toByteArray();
    }

    /** Añade la cabecera principal con el nombre y un distintivo de iniciales. */
    private void agregarCabecera(Document documento, Alumno alumno, Font titulo,
                                 Font etiqueta, Font iniciales) throws DocumentException, IOException {
        PdfPTable cabecera = new PdfPTable(new float[]{4, 1});
        cabecera.setWidthPercentage(100);

        PdfPCell identidad = new PdfPCell();
        identidad.setBorder(Rectangle.NO_BORDER);
        identidad.setBackgroundColor(AZUL_OSCURO);
        identidad.setPadding(18);

        Paragraph tipo = new Paragraph("CURRÍCULUM VITAE", etiqueta);
        tipo.setSpacingAfter(5);
        identidad.addElement(tipo);

        String nombre = unir(alumno.getNombre(), alumno.getApellidos());
        Paragraph nombreAlumno = new Paragraph(nombre.isBlank() ? "Alumno" : nombre, titulo);
        identidad.addElement(nombreAlumno);
        cabecera.addCell(identidad);

        Image foto = obtenerFoto(alumno);
        PdfPCell distintivo;
        if (foto == null) {
            distintivo = new PdfPCell(new Phrase(obtenerIniciales(alumno), iniciales));
        } else {
            distintivo = new PdfPCell();
            distintivo.setMinimumHeight(68);
            distintivo.setPadding(0);
            distintivo.setCellEvent(new EventoFotoCentrada(foto));
        }
        distintivo.setBorder(Rectangle.NO_BORDER);
        distintivo.setBackgroundColor(AZUL);
        distintivo.setHorizontalAlignment(Element.ALIGN_CENTER);
        distintivo.setVerticalAlignment(Element.ALIGN_MIDDLE);
        cabecera.addCell(distintivo);

        cabecera.setSpacingAfter(13);
        documento.add(cabecera);
    }

    /** Dibuja la foto ampliada y recortada para cubrir toda la celda. */
    private static class EventoFotoCentrada implements PdfPCellEvent {

        private final Image foto;

        private EventoFotoCentrada(Image foto) {
            this.foto = foto;
        }

        @Override
        public void cellLayout(PdfPCell celda, Rectangle posicion, PdfContentByte[] lienzos) {
            float ancho = posicion.getWidth();
            float alto = posicion.getHeight();
            float escala = Math.max(ancho / foto.getPlainWidth(), alto / foto.getPlainHeight());
            float anchoFoto = foto.getPlainWidth() * escala;
            float altoFoto = foto.getPlainHeight() * escala;
            float x = posicion.getLeft() + (ancho - anchoFoto) / 2;
            float y = posicion.getBottom() + (alto - altoFoto) / 2;

            PdfContentByte lienzo = lienzos[PdfPTable.BACKGROUNDCANVAS];
            lienzo.saveState();
            lienzo.rectangle(posicion.getLeft(), posicion.getBottom(), ancho, alto);
            lienzo.clip();
            lienzo.newPath();

            Image fotoAjustada = Image.getInstance(foto);
            fotoAjustada.scaleAbsolute(anchoFoto, altoFoto);
            fotoAjustada.setAbsolutePosition(x, y);
            try {
                lienzo.addImage(fotoAjustada);
            } catch (DocumentException excepcion) {
                throw new ErrorPdfExcepcion("No se pudo dibujar la foto del alumno en el PDF.", excepcion);
            } finally {
                lienzo.restoreState();
            }
        }
    }

    /** Carga la misma foto local que se muestra en el perfil del alumno. */
    private Image obtenerFoto(Alumno alumno) {
        java.nio.file.Path archivo = servicioFotoAlumno.obtenerArchivo(alumno);
        if (archivo == null) {
            return null;
        }
        try {
            return Image.getInstance(archivo.toString());
        } catch (DocumentException | IOException excepcion) {
            return null;
        }
    }

    /** Añade el correo, teléfono y localidad en una franja clara. */
    private void agregarContacto(Document documento, Alumno alumno,
                                 Font etiqueta, Font valor) throws DocumentException {
        List<String[]> datos = new ArrayList<>();
        agregarDato(datos, "CORREO", alumno.getCorreo());
        agregarDato(datos, "TELÉFONO", alumno.getTelefono());
        agregarDato(datos, "LOCALIDAD", alumno.getLocalidad());
        if (datos.isEmpty()) {
            return;
        }

        PdfPTable contacto = new PdfPTable(datos.size());
        contacto.setWidthPercentage(100);
        contacto.setSpacingAfter(8);
        for (String[] dato : datos) {
            PdfPCell celda = new PdfPCell();
            celda.setBorder(Rectangle.NO_BORDER);
            celda.setBackgroundColor(FONDO_CLARO);
            celda.setPadding(9);
            Paragraph tituloDato = new Paragraph(dato[0], etiqueta);
            tituloDato.setSpacingAfter(3);
            celda.addElement(tituloDato);
            celda.addElement(new Paragraph(dato[1], valor));
            contacto.addCell(celda);
        }
        documento.add(contacto);
    }

    /** Añade un encabezado de sección con una línea de color. */
    private void agregarSeccion(Document documento, String titulo, Font fuente)
            throws DocumentException {
        PdfPTable tabla = new PdfPTable(1);
        tabla.setWidthPercentage(100);
        PdfPCell celda = new PdfPCell(new Phrase(titulo, fuente));
        celda.setBorder(Rectangle.BOTTOM);
        celda.setBorderColor(AZUL);
        celda.setBorderWidth(1.4f);
        celda.setPaddingTop(10);
        celda.setPaddingBottom(6);
        tabla.addCell(celda);
        tabla.setSpacingAfter(4);
        documento.add(tabla);
    }

    private void agregarFormaciones(Document documento, List<Formacion> formaciones,
                                    Font titulo, Font metadatos, Font texto) throws DocumentException {
        for (Formacion formacion : formaciones) {
            agregarEntrada(documento, formacion.getNombre(), formacion.getCentro(),
                    rangoFechas(formacion.getFechaInicio(), formacion.getFechaFin(), formacion.isEnCurso()),
                    formacion.getDescripcion(), titulo, metadatos, texto);
        }
    }

    private void agregarExperiencias(Document documento, List<Experiencia> experiencias,
                                     Font titulo, Font metadatos, Font texto) throws DocumentException {
        for (Experiencia experiencia : experiencias) {
            agregarEntrada(documento, experiencia.getNombre(), experiencia.getEmpresa(),
                    rangoFechas(experiencia.getFechaInicio(), experiencia.getFechaFin(), experiencia.isTrabajoActual()),
                    experiencia.getDescripcion(), titulo, metadatos, texto);
        }
    }

    private void agregarCursos(Document documento, List<Curso> cursos,
                               Font titulo, Font metadatos) throws DocumentException {
        for (Curso curso : cursos) {
            String fecha = curso.getFechaObtencion() == null
                    ? "" : curso.getFechaObtencion().format(FORMATO_FECHA);
            String duracion = curso.getDuracionHoras() == null
                    ? "" : curso.getDuracionHoras() + " horas";
            agregarEntrada(documento, curso.getNombre(), curso.getEntidadFormadora(),
                    unir(fecha, duracion), "", titulo, metadatos, metadatos);
        }
    }

    private void agregarAptitudes(Document documento, List<Aptitud> aptitudes,
                                  Font titulo, Font metadatos) throws DocumentException {
        for (Aptitud aptitud : aptitudes) {
            agregarEntrada(documento, aptitud.getNombre(), "", aptitud.getNivel(),
                    "", titulo, metadatos, metadatos);
        }
    }

    private void agregarIdiomas(Document documento, List<Idioma> idiomas,
                                Font titulo, Font metadatos) throws DocumentException {
        for (Idioma idioma : idiomas) {
            agregarEntrada(documento, idioma.getNombre(), "", idioma.getNivel(),
                    "", titulo, metadatos, metadatos);
        }
    }

    /** Distribuye cada elemento en título, entidad, fechas y descripción. */
    private void agregarEntrada(Document documento, String titulo, String entidad, String fechas,
                                String descripcion, Font fuenteTitulo, Font metadatos, Font texto)
            throws DocumentException {
        PdfPTable entrada = new PdfPTable(new float[]{4, 1.5f});
        entrada.setWidthPercentage(100);
        entrada.setKeepTogether(true);

        PdfPCell contenido = new PdfPCell();
        contenido.setBorder(Rectangle.BOTTOM);
        contenido.setBorderColor(GRIS_CLARO);
        contenido.setPaddingTop(6);
        contenido.setPaddingBottom(8);
        contenido.setPaddingRight(8);
        contenido.addElement(new Paragraph(titulo == null ? "" : titulo, fuenteTitulo));
        if (entidad != null && !entidad.isBlank()) {
            Paragraph organizacion = new Paragraph(entidad, metadatos);
            organizacion.setSpacingBefore(2);
            contenido.addElement(organizacion);
        }
        if (descripcion != null && !descripcion.isBlank()) {
            Paragraph detalle = new Paragraph(descripcion, texto);
            detalle.setSpacingBefore(4);
            contenido.addElement(detalle);
        }
        entrada.addCell(contenido);

        PdfPCell fechasCelda = new PdfPCell(new Phrase(fechas == null ? "" : fechas, metadatos));
        fechasCelda.setBorder(Rectangle.BOTTOM);
        fechasCelda.setBorderColor(GRIS_CLARO);
        fechasCelda.setHorizontalAlignment(Element.ALIGN_RIGHT);
        fechasCelda.setVerticalAlignment(Element.ALIGN_TOP);
        fechasCelda.setPaddingTop(7);
        fechasCelda.setPaddingBottom(8);
        entrada.addCell(fechasCelda);

        entrada.setSpacingAfter(2);
        documento.add(entrada);
    }

    private void agregarDato(List<String[]> datos, String etiqueta, String valor) {
        if (valor != null && !valor.isBlank()) {
            datos.add(new String[]{etiqueta, valor});
        }
    }

    private String obtenerIniciales(Alumno alumno) {
        String nombre = primeraLetra(alumno.getNombre());
        String apellido = primeraLetra(alumno.getApellidos());
        String resultado = (nombre + apellido).toUpperCase(Locale.ROOT);
        return resultado.isBlank() ? "CV" : resultado;
    }

    private String primeraLetra(String valor) {
        return valor == null || valor.isBlank() ? "" : valor.substring(0, 1);
    }

    private String rangoFechas(LocalDate fechaInicio, LocalDate fechaFin, boolean enCurso) {
        String inicio = fechaInicio == null ? "" : fechaInicio.format(FORMATO_FECHA);
        String fin = enCurso ? "En curso" : fechaFin == null ? "" : fechaFin.format(FORMATO_FECHA);
        return unir(inicio, fin);
    }

    private String unir(String... partes) {
        List<String> valores = new ArrayList<>();
        for (String parte : partes) {
            agregarSiHay(valores, parte);
        }
        return String.join(" · ", valores);
    }

    private void agregarSiHay(List<String> valores, String valor) {
        if (valor != null && !valor.isBlank()) {
            valores.add(valor);
        }
    }
}