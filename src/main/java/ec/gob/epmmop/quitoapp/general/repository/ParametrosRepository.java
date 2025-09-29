package ec.gob.epmmop.quitoapp.general.repository;

import ec.gob.epmmop.quitoapp.general.model.Parametros;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ParametrosRepository extends JpaRepository<Parametros, Integer> {

    Parametros findByPrmSecuencial(Integer prmSecuencial);
}
