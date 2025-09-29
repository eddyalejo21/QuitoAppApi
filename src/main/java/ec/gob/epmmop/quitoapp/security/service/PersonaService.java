package ec.gob.epmmop.quitoapp.security.service;

import ec.gob.epmmop.quitoapp.config.JwtUtil;
import ec.gob.epmmop.quitoapp.general.service.EmailService;
import ec.gob.epmmop.quitoapp.security.dto.*;
import ec.gob.epmmop.quitoapp.security.model.Persona;
import ec.gob.epmmop.quitoapp.security.model.Usuario;
import ec.gob.epmmop.quitoapp.security.repository.PersonaRepository;
import ec.gob.epmmop.quitoapp.security.repository.UsuarioRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class PersonaService {

    private final PersonaRepository personaRepository;
    private final UsuarioRepository usuarioRepository;

    private final JwtUtil jwtUtil;
    private final EmailService emailService;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    @Transactional
    public RegistroPersonaResponse registrar(RegistroPersonaRequest request) {

        // Verificar si el correo ya existe
        if (usuarioRepository.findByUsuCorreo(request.getCorreo()).isPresent()) {
            throw new IllegalArgumentException("El correo ya está registrado");
        }

        Persona persona = new Persona();
        persona.setPerIdentificacion(request.getIdentificacion().trim());
        persona.setPerNombre(request.getNombre().trim());
        persona.setPerTelefono(request.getTelefono().trim());
        persona.setPerFechaRegistro(LocalDateTime.now());
        persona.setPerEstado(false);

        Persona personaGuardada = personaRepository.save(persona);

        // Crear usuario asociado
        Usuario usuario = new Usuario();
        usuario.setUsuCorreo(request.getCorreo().trim());
        usuario.setUsuNickname(request.getNickname().trim());
        usuario.setUsuClave(encoder.encode(request.getClave())); // encriptar clave
        usuario.setUsuRecupera(false);
        usuario.setUsuToken(generarTokenNumerico());
        usuario.setUsuTokenCrea(LocalDateTime.now());
        usuario.setUsuTokenExpira(LocalDateTime.now().plusMinutes(5));
        usuario.setPersona(personaGuardada);
        usuarioRepository.save(usuario);

        // Vincular ambos objetos en memoria
        personaGuardada.setUsuario(usuario);

        emailService.enviarCorreoRegistro(usuario);

        return new RegistroPersonaResponse(
                persona.getPerSecuencial(),
                persona.getPerNombre()
        );
    }

    @Transactional
    public VerifyResponse verificarToken(VerifyRequest request) {
        return usuarioRepository.findByUsuCorreo(request.correo())
                .map(usuario -> {
                    boolean valido = usuario.getUsuToken().equals(request.token());

                    if (valido) {
                        // ✅ Generar el JWT con correo + nickname
                        String jwt = jwtUtil.generarToken(
                                usuario.getUsuCorreo(),
                                usuario.getUsuNickname()
                        );

                        // Opcional: invalidar el código actual generando uno nuevo
                        int nuevoToken = generarTokenNumerico();
                        usuario.setUsuToken(nuevoToken);
                        usuario.setUsuTokenCrea(LocalDateTime.now());
                        usuario.setUsuTokenExpira(LocalDateTime.now().plusMinutes(5));

                        Persona persona = usuario.getPersona();
                        if (persona != null) {
                            persona.setPerEstado(true);
                        }

                        usuarioRepository.save(usuario);

                        // ✅ Retornamos respuesta con confirmado + token
                        return new VerifyResponse(true, jwt);
                    }

                    // ❌ Código incorrecto → confirmado=false, sin token
                    return new VerifyResponse(false, null);
                })
                .orElse(new VerifyResponse(false, null)); // ❌ Correo no existe
    }

    public boolean existeCorreo(String correo) {
        return usuarioRepository.findByUsuCorreo(correo.trim()).isPresent();
    }

    public UsuarioResponse obtenerUsuario(String email){
        var usuario = usuarioRepository.findByUsuCorreo(email)
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado"));

        System.out.println(usuario.getPersona().getPerNombre());

        return UsuarioResponse.builder()
                .nickname(usuario.getUsuNickname())
                .nombrePersona(usuario.getPersona().getPerNombre())
                .telefonoPersona(usuario.getPersona().getPerTelefono())
                .identificacionPersona(usuario.getPersona().getPerIdentificacion())
                .correo(usuario.getUsuCorreo())
                .build();
    }

    public UsuarioResponse modificarUsuario(UsuarioRequest request){
        var usuario = usuarioRepository.findByUsuCorreo(request.getCorreo())
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado"));

        usuario.setUsuNickname(request.getNickname());
        usuarioRepository.save(usuario);

        return UsuarioResponse.builder()
                .nickname(usuario.getUsuNickname())
                .nombrePersona(usuario.getPersona().getPerNombre())
                .telefonoPersona(usuario.getPersona().getPerTelefono())
                .identificacionPersona(usuario.getPersona().getPerIdentificacion())
                .correo(usuario.getUsuCorreo())
                .build();
    }

    private int generarTokenNumerico() {
        SecureRandom random = new SecureRandom();
        int numero = 100000 + random.nextInt(900000); // asegura 6 dígitos
        return numero;
    }

}
