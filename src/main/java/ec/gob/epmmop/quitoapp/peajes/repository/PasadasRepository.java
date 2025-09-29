package ec.gob.epmmop.quitoapp.peajes.repository;

import ec.gob.epmmop.quitoapp.peajes.model.Pasadas;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PasadasRepository extends JpaRepository<Pasadas, Integer> {

    List<Pasadas> findByPasPlaca(String placa);
}
