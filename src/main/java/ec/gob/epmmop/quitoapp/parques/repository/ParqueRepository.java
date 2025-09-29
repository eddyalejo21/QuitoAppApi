package ec.gob.epmmop.quitoapp.parques.repository;

import ec.gob.epmmop.quitoapp.parques.model.Parque;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ParqueRepository extends JpaRepository<Parque, Integer> {
}
