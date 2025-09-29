package ec.gob.epmmop.quitoapp.estacionamientos.service;

import ec.gob.epmmop.quitoapp.estacionamientos.dto.EstacionamientoResponse;
import ec.gob.epmmop.quitoapp.estacionamientos.model.Estacionamiento;
import ec.gob.epmmop.quitoapp.estacionamientos.repository.EstacionamientoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EstacionamientoService {

    private final EstacionamientoRepository estacionamientoRepository;

    public List<EstacionamientoResponse> listarByGrupoEstacionamiento(Integer idGrupo) {
        var listaEstacionamientos = estacionamientoRepository.listarByGrupoEstacionamiento(idGrupo)
                .stream()
                .filter(Estacionamiento::getEstEstado)
                .map(x -> {
                    var dto = new EstacionamientoResponse();
                    dto.setIdEstacionamiento(x.getEstSecuencial());
                    dto.setNombreEstacionamiento(x.getEstNombre());
                    dto.setDireccionEstacionamiento(x.getEstDireccion());
                    dto.setCapacidadEstacionamiento(x.getEstCapacidad());
                    dto.setImagenEstacionamiento(x.getEstImagen());
                    dto.setUbicacionEstacionamiento(x.getEstUbicacion());
                    return dto;
                })
                .toList();

        if (listaEstacionamientos.isEmpty()) {
            throw new IllegalArgumentException("No existen estacionamientos en este grupo");
        }

        return listaEstacionamientos;
    }
}
