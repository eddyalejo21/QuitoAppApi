package ec.gob.epmmop.quitoapp.parques.repository;

import ec.gob.epmmop.quitoapp.parques.model.Parrilla;
import ec.gob.epmmop.quitoapp.security.model.Persona;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ParrillaRepository extends JpaRepository<Parrilla, Integer> {

    Optional<Parrilla> findByAsaSecuencial(@Param("codigo") Integer codigo);

@Query(value = "FROM Parrilla p WHERE p.parque.parSecuencial = :idParque AND p.asaSecuencial NOT IN (SELECT r.parrilla.asaSecuencial FROM ReservaParrilla r WHERE EXTRACT (YEAR FROM r.repFechaReserva) = :anio AND EXTRACT (MONTH FROM r.repFechaReserva) = :mes AND EXTRACT (DAY FROM r.repFechaReserva) = :dia)")
    List<Parrilla> listarParrillasDisponibles(@Param("idParque") Integer idParque, @Param("anio") Integer anio, @Param("mes") Integer mes, @Param("dia") Integer dia);
}
