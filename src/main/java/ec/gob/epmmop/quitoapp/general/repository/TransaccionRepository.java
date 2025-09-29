package ec.gob.epmmop.quitoapp.general.repository;

import ec.gob.epmmop.quitoapp.general.model.Transaccion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface TransaccionRepository extends JpaRepository<Transaccion, Integer> {

    @Query("FROM Transaccion t WHERE t.persona.usuario.usuSecuencial = :idUsuario ORDER BY t.trxFechaRegistro DESC")
    List<Transaccion> listarTransacciones(@Param("idUsuario")Integer idUsuario);
}
