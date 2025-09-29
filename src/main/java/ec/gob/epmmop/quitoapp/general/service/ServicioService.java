package ec.gob.epmmop.quitoapp.general.service;

import ec.gob.epmmop.quitoapp.general.dto.ServicioResponse;
import ec.gob.epmmop.quitoapp.general.model.Servicio;
import ec.gob.epmmop.quitoapp.general.repository.ServicioRespository;
import ec.gob.epmmop.quitoapp.security.dto.RegistroPersonaRequest;
import ec.gob.epmmop.quitoapp.security.dto.RegistroPersonaResponse;
import ec.gob.epmmop.quitoapp.security.model.Persona;
import ec.gob.epmmop.quitoapp.security.model.Usuario;
import ec.gob.epmmop.quitoapp.security.service.PersonaService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class ServicioService {

    private final ServicioRespository servicioRespository;

    @Transactional
    public ServicioResponse obtenerServicio(String codigo) {
        return servicioRespository.findAll().stream()
                .filter(s -> s.getSerCodigo().equalsIgnoreCase(codigo.trim()))
                .findFirst()
                .map(servicio -> {
                    ServicioResponse response = new ServicioResponse();
                    response.setIdServicio(servicio.getSerSecuencial()); // ajusta según tu entidad
                    response.setNombreServicio(servicio.getSerNombre());
                    response.setPrecioServicio(servicio.getSerPrecio().toString());
                    return response;
                })
                .orElseThrow(() -> new IllegalArgumentException("No existe el servicio solicitado"));
    }
}
