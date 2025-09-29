package ec.gob.epmmop.quitoapp.parques.service;

import ec.gob.epmmop.quitoapp.parques.dto.ParrillaRequest;
import ec.gob.epmmop.quitoapp.parques.dto.ParrillaResponse;
import ec.gob.epmmop.quitoapp.parques.model.Parrilla;
import ec.gob.epmmop.quitoapp.parques.repository.ParrillaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ParrillaService {

    private final ParrillaRepository parrillaRepository;

    public List<ParrillaResponse> listarParrillasDisponibles(ParrillaRequest request) {

        System.out.println("Parque: " + request.getIdParque());
        System.out.println("Fecha: " + request.getFechaReserva());
        String fechaConGuion = request.getFechaReserva().replace('/', '-');
        LocalDate fechaReserva = LocalDate.parse(fechaConGuion);

        var listaParrillasDisponibles = parrillaRepository.listarParrillasDisponibles(request.getIdParque(), fechaReserva.getYear(), fechaReserva.getMonthValue(), fechaReserva.getDayOfMonth())
                .stream()
                .filter(Parrilla::getAsaEstado)
                .map(x -> {
                    var dto = new ParrillaResponse();
                    dto.setIdParrilla(x.getAsaSecuencial());
                    dto.setNombreParrilla(x.getAsaNombre());
                    dto.setDetalleParrilla(x.getAsaDetalle());
                    dto.setCapacidad(x.getAsaCapacidad());
                    dto.setImagen(x.getAsaImagen());
                    dto.setUbicacion(x.getAsaUbicacion());
                    dto.setPerteneceGrupo(x.getAsaGrupo());
                    dto.setNombreGrupo(x.getAsaNombreGrupo());
                    dto.setParque(x.getParque());
                    return dto;
                })
                .toList();

        System.out.println("Parrillas: " + listaParrillasDisponibles.size());
        if (listaParrillasDisponibles.isEmpty()) {
            throw new IllegalArgumentException("No existen parrillas disponibles para la fecha seleccionada");
        }

        return listaParrillasDisponibles;
    }
}
