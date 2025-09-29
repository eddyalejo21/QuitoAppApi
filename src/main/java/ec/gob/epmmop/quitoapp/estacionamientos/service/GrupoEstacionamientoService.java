package ec.gob.epmmop.quitoapp.estacionamientos.service;

import ec.gob.epmmop.quitoapp.estacionamientos.dto.GrupoEstacionamientoResponse;
import ec.gob.epmmop.quitoapp.estacionamientos.model.GrupoEstacionamiento;
import ec.gob.epmmop.quitoapp.estacionamientos.repository.GrupoEstacionamientoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GrupoEstacionamientoService {

    private final GrupoEstacionamientoRepository grupoEstacionamientoRepository;

    public List<GrupoEstacionamientoResponse> listarGrupoEstacionamientos() {
        var listaGrupoEstacionamientos = grupoEstacionamientoRepository.findAll()
                .stream()
                .filter(GrupoEstacionamiento::getGreEstado)
                .map(grupo -> {
                    var dto = new GrupoEstacionamientoResponse();
                    dto.setIdGrupo(grupo.getGreSecuencial()); // ajusta al nombre real del campo id
                    dto.setNombreGrupo(grupo.getGreNombre()); // ajusta al nombre real del campo nombre
                    return dto;
                })// solo los que tienen true
                .toList();

        if (listaGrupoEstacionamientos.isEmpty()) {
            throw new IllegalArgumentException("No existen grupos de estacionamiento activos");
        }

        return listaGrupoEstacionamientos;

    }
}
