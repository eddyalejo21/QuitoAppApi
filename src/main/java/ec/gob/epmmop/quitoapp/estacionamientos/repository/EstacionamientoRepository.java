package ec.gob.epmmop.quitoapp.estacionamientos.repository;

import ec.gob.epmmop.quitoapp.estacionamientos.model.Estacionamiento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface EstacionamientoRepository extends JpaRepository<Estacionamiento, Integer> {

    @Query("FROM Estacionamiento e WHERE e.grupoEstacionamiento.greSecuencial = :idGrupo")
    List<Estacionamiento> listarByGrupoEstacionamiento(@Param("idGrupo") Integer idGrupo);
}
