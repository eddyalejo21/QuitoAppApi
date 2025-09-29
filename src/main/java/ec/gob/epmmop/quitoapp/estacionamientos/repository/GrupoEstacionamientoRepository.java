package ec.gob.epmmop.quitoapp.estacionamientos.repository;

import ec.gob.epmmop.quitoapp.estacionamientos.model.GrupoEstacionamiento;
import ec.gob.epmmop.quitoapp.security.model.Persona;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface GrupoEstacionamientoRepository extends JpaRepository<GrupoEstacionamiento, Integer> {

}
