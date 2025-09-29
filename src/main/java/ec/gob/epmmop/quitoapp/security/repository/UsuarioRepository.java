package ec.gob.epmmop.quitoapp.security.repository;

import ec.gob.epmmop.quitoapp.security.model.Persona;
import ec.gob.epmmop.quitoapp.security.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {

    Optional<Usuario> findByUsuCorreo(@Param("correo") String correo);

    @Query("FROM Usuario u WHERE u.usuCorreo = :correo AND u.usuToken = :token AND u.persona.perEstado = true ")
    Optional<Usuario> verificarCorreoToken(@Param("correo") String correo, @Param("token") Integer token);


}
