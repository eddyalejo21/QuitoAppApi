package ec.gob.epmmop.quitoapp.general.repository;

import ec.gob.epmmop.quitoapp.general.model.Servicio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface ServicioRespository extends JpaRepository<Servicio, Integer> {

    Optional<Servicio> findBySerCodigo(@Param("codigo") String codigo);
}
