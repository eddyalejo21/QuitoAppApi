package ec.gob.epmmop.quitoapp.general.service;

import ec.gob.epmmop.quitoapp.security.model.Usuario;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailService {

    private final JavaMailSender mailSender;

    public void enviarCorreoRegistro(Usuario usuario) {
        try {
            System.out.println("Enviando Correo de Registro a " + usuario.getUsuCorreo());
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

            helper.setFrom("eddy.trejo@epmmop.gob.ec");
            helper.setTo(usuario.getUsuCorreo());
            helper.setSubject("Bienvenido a Quito a tu Alcance, " + usuario.getUsuNickname());

            String contenidoHtml = """
                    <html>
                      <body style="font-family: Arial, sans-serif; color: #333; margin: 0; padding: 0;">
                        <div style="max-width: 600px; margin: 0 auto; padding: 20px;">
                    
                          <h2 style="color: #244084; text-align: center;">Hola %s,</h2>
                          <p style="color: #244084; text-align: center; font-size: 16px;">
                            ¡Gracias por registrarte en la app <b>Quito a tu Alcance</b>!
                          </p>
                    
                          <p style="text-align: center; font-size: 16px;">
                            Este es tu <b>código de validación</b>:
                          </p>
                    
                          <div style="text-align: center; margin: 20px 0;">
                              <div style="padding: 15px; background: #f9f9f9; border-radius: 8px; 
                                          display: inline-block; font-size: 28px; font-weight: bold; 
                                          letter-spacing: 6px; color: #0073B7; margin: 0 auto; 
                                          text-align: center;">
                                %s
                              </div>
                          </div>
                    
                          <br>
                    
                          <p style="color: #555; text-align: center; font-size: 14px;">
                            Este código tiene una vigencia limitada.<br>
                            Si no fuiste tú quien creó esta cuenta, por favor ignora este correo.
                          </p>
                    
                          <hr style="margin: 30px 0;">
                    
                          <div style="text-align: center; margin-top: 10px;">
                            <img src="http://www.epmmop.gob.ec/epmmop/images/banners/logoReportes.jpg" 
                                 alt="Logo EPMMOP" 
                                 style="max-width: 200px; height: auto;">
                          </div>
                          <small style="color: #777; display: block; text-align: center; margin-top: 10px;">
                            Quito a tu Alcance - Empresa Pública Metropolitana de Obras Públicas
                          </small>
                        </div>
                      </body>
                    </html>
                    """.formatted(usuario.getUsuNickname(), usuario.getUsuToken());

            helper.setText(contenidoHtml, true); // true = HTML

            mailSender.send(message);
            System.out.println("📧 Correo enviado correctamente a " + usuario.getUsuCorreo());

        } catch (MessagingException e) {
            throw new RuntimeException("Error al enviar correo", e);
        }
    }

    public void enviarCorreoIngreso(Usuario usuario) {
        try {
            System.out.println("Enviando Correo de Registro a " + usuario.getUsuCorreo());
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

            helper.setFrom("eddy.trejo@epmmop.gob.ec");
            helper.setTo(usuario.getUsuCorreo());
            helper.setSubject("Bienvenido a Quito a tu Alcance, " + usuario.getUsuNickname());

            String contenidoHtml = """
                    <html>
                      <body style="font-family: Arial, sans-serif; color: #333; margin: 0; padding: 0;">
                        <div style="max-width: 600px; margin: 0 auto; padding: 20px;">
                    
                          <h2 style="color: #244084; text-align: center;">Hola %s,</h2>
                          <p style="color: #244084; text-align: center; font-size: 16px;">
                            ¡Estás a punto de ingresar a la App <b>Quito a tu Alcance</b>!
                          </p>
                    
                          <p style="text-align: center; font-size: 16px;">
                            Este es tu <b>código de validación</b>:
                          </p>
                    
                          <div style="text-align: center; margin: 20px 0;">
                              <div style="padding: 15px; background: #f9f9f9; border-radius: 8px; 
                                          display: inline-block; font-size: 28px; font-weight: bold; 
                                          letter-spacing: 6px; color: #0073B7; margin: 0 auto; 
                                          text-align: center;">
                                %s
                              </div>
                          </div>
                    
                          <br>
                    
                          <p style="color: #555; text-align: center; font-size: 14px;">
                            Este código tiene una vigencia limitada.<br>
                            Si no fuiste tú quien creó esta cuenta, por favor ignora este correo.
                          </p>
                    
                          <hr style="margin: 30px 0;">
                    
                          <div style="text-align: center; margin-top: 10px;">
                            <img src="http://www.epmmop.gob.ec/epmmop/images/banners/logoReportes.jpg" 
                                 alt="Logo EPMMOP" 
                                 style="max-width: 200px; height: auto;">
                          </div>
                          <small style="color: #777; display: block; text-align: center; margin-top: 10px;">
                            Quito a tu Alcance - Empresa Pública Metropolitana de Obras Públicas
                          </small>
                        </div>
                      </body>
                    </html>
                    """.formatted(usuario.getUsuNickname(), usuario.getUsuToken());

            helper.setText(contenidoHtml, true); // true = HTML

            mailSender.send(message);
            System.out.println("📧 Correo enviado correctamente a " + usuario.getUsuCorreo());

        } catch (MessagingException e) {
            throw new RuntimeException("Error al enviar correo", e);
        }
    }
}
