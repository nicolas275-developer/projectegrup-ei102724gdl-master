package es.uji.ei1027.cursesmuntanya.utils;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.PdfWriter;
import es.uji.ei1027.cursesmuntanya.model.Carrera;
import es.uji.ei1027.cursesmuntanya.model.Competicion;
import es.uji.ei1027.cursesmuntanya.model.Inscripcion;
import es.uji.ei1027.cursesmuntanya.model.Participante;

import java.io.ByteArrayOutputStream;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter; // Import for formatting

public class PdfGenerator {

    public static byte[] generarConfirmacionInscripcion(
            Inscripcion inscripcion,
            Carrera carrera,
            Competicion competicion,
            Participante participante,
            LocalDate fecha, // This is your 'fechaRecogidaDorsal'
            LocalTime hora   // This is your 'horaRecogidaDorsal'
    ) throws Exception {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        Document document = new Document();
        PdfWriter.getInstance(document, baos);
        document.open();

        Font titleFont = new Font(Font.FontFamily.HELVETICA, 18, Font.BOLD);
        Font subtitleFont = new Font(Font.FontFamily.HELVETICA, 14, Font.BOLD);
        Font normalFont = new Font(Font.FontFamily.HELVETICA, 12);

        // Define formatters for date and time
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm");


        // Título principal
        document.add(new Paragraph("Comprobante de inscripción", titleFont));
        document.add(Chunk.NEWLINE);

        // Carrera
        document.add(new Paragraph("🏁 Carrera", subtitleFont));
        document.add(new Paragraph("Nombre: " + carrera.getRuta(), normalFont));
        document.add(new Paragraph("Distancia: " + carrera.getDistancia() + " km", normalFont));
        document.add(new Paragraph("Elevación: " + carrera.getElevacion() + " m", normalFont));
        document.add(new Paragraph("Edad mínima: " + carrera.getEdadMinima() + " años", normalFont));
        document.add(new Paragraph("Género: " + carrera.getGenero(), normalFont));
        document.add(new Paragraph("Complejidad: " + carrera.getComplejidad(), normalFont));
        document.add(Chunk.NEWLINE);

        // Competición
        document.add(new Paragraph("📅 Competición", subtitleFont));
        document.add(new Paragraph("Nombre: " + competicion.getNombre(), normalFont));
        document.add(new Paragraph("Fecha de celebración: " + competicion.getFechaCelebracion().format(dateFormatter), normalFont)); // Format the date

        document.add(new Paragraph("Fecha recogida dorsal: " + fecha.format(dateFormatter), normalFont)); // Display 'fecha'
        document.add(new Paragraph("Hora recogida dorsal: " + hora.format(timeFormatter), normalFont));   // Display 'hora'
        document.add(Chunk.NEWLINE);

        // Participante
        document.add(new Paragraph("👤 Participante", subtitleFont));
        document.add(new Paragraph("Nombre: " + participante.getNombre(), normalFont));
        document.add(new Paragraph("Federado: " + participante.getNumFederado(), normalFont));
        document.add(new Paragraph("Email: " + participante.getEmail(), normalFont));
        document.add(new Paragraph("Teléfono: " + participante.getTelefono(), normalFont));
        document.add(new Paragraph("Código Postal: " + participante.getCodigoPostal(), normalFont));
        document.add(new Paragraph("Provincia: " + participante.getProvincia(), normalFont));
        document.add(new Paragraph("Nacionalidad: " + participante.getNacionalidad(), normalFont));
        document.add(Chunk.NEWLINE);

        // Inscripción
        document.add(new Paragraph("📝 Detalles de inscripción", subtitleFont));
        document.add(new Paragraph("Fecha de inscripción: " + inscripcion.getFechaInscripcion().format(dateFormatter), normalFont)); // Format the date
        document.add(new Paragraph("Año de ficha de club: " + inscripcion.getAnyo(), normalFont));
        document.add(new Paragraph("Dorsal asignado: " + inscripcion.getDorsal(), normalFont));

        document.close();
        return baos.toByteArray();
    }
}