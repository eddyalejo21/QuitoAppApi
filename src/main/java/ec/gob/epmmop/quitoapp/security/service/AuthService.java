package ec.gob.epmmop.quitoapp.security.service;

import ec.gob.epmmop.quitoapp.config.JwtUtil;
import ec.gob.epmmop.quitoapp.general.service.EmailService;
import ec.gob.epmmop.quitoapp.security.CuentaNoActivadaException;
import ec.gob.epmmop.quitoapp.security.dto.LoginRequest;
import ec.gob.epmmop.quitoapp.security.dto.LoginResponse;
import ec.gob.epmmop.quitoapp.security.dto.VerifyRequest;
import ec.gob.epmmop.quitoapp.security.dto.VerifyResponse;
import ec.gob.epmmop.quitoapp.security.model.Persona;
import ec.gob.epmmop.quitoapp.security.model.Usuario;
import ec.gob.epmmop.quitoapp.security.repository.PersonaRepository;
import ec.gob.epmmop.quitoapp.security.repository.UsuarioRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final PersonaRepository personaRepository;
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder encoder;
    private final JwtUtil jwtUtil;
    private final EmailService emailService;

    public void login(LoginRequest request) {
        var usuario = usuarioRepository.findByUsuCorreo(request.correo())
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado"));

        if (!encoder.matches(request.password(), usuario.getUsuClave())) {
            throw new IllegalArgumentException("Credenciales inválidas");
        }

        if (usuario.getPersona() == null || !usuario.getPersona().getPerEstado()) {
            throw new CuentaNoActivadaException(
                    "La cuenta no ha sido activada",
                    usuario.getUsuCorreo(),
                    usuario.getUsuToken()
            );
        }
        generarCodigoIngreso(usuario);
    }

    @Transactional
    public void generarCodigoIngreso(Usuario usuario) {
        int nuevoCodigo = generarTokenNumerico();
        usuario.setUsuToken(nuevoCodigo); // aquí "token" es el código de 6 dígitos en la DB
        usuario.setUsuTokenCrea(LocalDateTime.now());
        usuario.setUsuTokenExpira(LocalDateTime.now().plusMinutes(5));

        usuarioRepository.save(usuario);

        emailService.enviarCorreoIngreso(usuario);
        System.out.println("📧 Nuevo código de ingreso enviado a: " + usuario.getUsuCorreo());
    }

//    @Transactional
//    public void validarIngreso(String correo) {
//        usuarioRepository.findByUsuCorreo(correo)
//                .ifPresentOrElse(usuario -> {
//                    int nuevoToken = generarTokenNumerico();
//                    usuario.setUsuToken(nuevoToken);
//                    usuario.setUsuTokenCrea(LocalDateTime.now());
//                    usuario.setUsuTokenExpira(LocalDateTime.now().plusMinutes(5));
//
//                    usuarioRepository.save(usuario);
//
//                    emailService.enviarCorreoIngreso(usuario);
//                    System.out.println("📧 Nuevo token enviado a: " + usuario.getUsuCorreo());
//                }, () -> System.out.println("⚠️ Usuario no encontrado con correo: " + correo));
//    }

    @Transactional
    public void reenviarToken(String correo) {
        usuarioRepository.findByUsuCorreo(correo)
                .ifPresentOrElse(usuario -> {
                    int nuevoToken = generarTokenNumerico();
                    usuario.setUsuToken(nuevoToken);
                    usuario.setUsuTokenCrea(LocalDateTime.now());
                    usuario.setUsuTokenExpira(LocalDateTime.now().plusMinutes(5));

                    usuarioRepository.save(usuario);

                    emailService.enviarCorreoRegistro(usuario);
                    System.out.println("📧 Nuevo token enviado a: " + usuario.getUsuCorreo());
                }, () -> System.out.println("⚠️ Usuario no encontrado con correo: " + correo));
    }

    @Transactional
    public LoginResponse verifyAccount(String correo, int codigo) {
        var usuario = usuarioRepository.findByUsuCorreo(correo)
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado"));

        if (usuario.getUsuToken() == null) {
            throw new IllegalArgumentException("El código no existe o no ha sido generado");
        }

        if (!usuario.getUsuToken().equals(codigo)) {
            throw new IllegalArgumentException("El código no es válido");
        }

        // ✅ Generar el JWT ya que el código coincide
        String token = jwtUtil.generarToken(
                usuario.getUsuCorreo(),
                usuario.getUsuNickname()
        );

        return new LoginResponse(token, usuario.getUsuNickname());
    }

    private int generarTokenNumerico() {
        SecureRandom random = new SecureRandom();
        return 100000 + random.nextInt(900000); // 6 dígitos
    }
}
