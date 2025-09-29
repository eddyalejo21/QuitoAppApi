package ec.gob.epmmop.quitoapp.general.repository;

import ec.gob.epmmop.quitoapp.general.model.FormaDePago;
import ec.gob.epmmop.quitoapp.security.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface FormaDePagoRepository extends JpaRepository<FormaDePago, Long> {

    Optional<FormaDePago> findByFrpSecuencial(@Param("idForma") Integer idForma);
}
