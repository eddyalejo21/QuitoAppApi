package ec.gob.epmmop.quitoapp.parques.service;

import ec.gob.epmmop.quitoapp.parques.dto.ParqueResponse;
import ec.gob.epmmop.quitoapp.parques.model.Parque;
import ec.gob.epmmop.quitoapp.parques.repository.ParqueRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ParqueService {

    private final ParqueRepository parqueRepository;

    public List<ParqueResponse> listarParquesBBQ() {
        var listaParquesBBQ = parqueRepository.findAll()
                .stream()
                .filter(Parque::getParEstado)
                .filter(Parque::getParParrilla)
                .map(x -> {
                    var dto = new ParqueResponse();
                    dto.setIdParque(x.getParSecuencial());
                    dto.setNombreParque(x.getParNombre());
                    return dto;
                })
                .toList();

        if (listaParquesBBQ.isEmpty()) {
            throw new IllegalArgumentException("No existen parques con servicio de parrillas");
        }

        return listaParquesBBQ;
    }
}
