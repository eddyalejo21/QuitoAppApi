package ec.gob.epmmop.quitoapp.security.repository;

import ec.gob.epmmop.quitoapp.security.model.Persona;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface PersonaRepository extends JpaRepository<Persona, Integer> {

    Optional<Persona> findByPerIdentificacion(@Param("identificacion")String identificacion);


}
