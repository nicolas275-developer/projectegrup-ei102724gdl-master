package es.uji.ei1027.cursesmuntanya.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import javax.mail.internet.MimeMessage;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void enviarConfirmacionInscripcion(String emailDestino, byte[] pdfAdjunto, String nombreArchivo) throws Exception {
        MimeMessage mensaje = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(mensaje, true);

        helper.setTo(emailDestino);
        helper.setSubject("Confirmación de inscripción");
        helper.setText("Gracias por inscribirte. Adjuntamos tu comprobante de inscripción en PDF.");
        helper.addAttachment(nombreArchivo, new ByteArrayResource(pdfAdjunto));

        mailSender.send(mensaje);
    }
}
