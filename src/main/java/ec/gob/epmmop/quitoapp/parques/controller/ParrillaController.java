package ec.gob.epmmop.quitoapp.parques.controller;

import ec.gob.epmmop.quitoapp.config.ApiResponse;
import ec.gob.epmmop.quitoapp.parques.dto.ParrillaRequest;
import ec.gob.epmmop.quitoapp.parques.dto.ParrillaResponse;
import ec.gob.epmmop.quitoapp.parques.service.ParrillaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/bookings")
@RequiredArgsConstructor
public class ParrillaController {

    private final ParrillaService parrillaService;

    @PostMapping("/listAvailable")
    public ResponseEntity<ApiResponse<List<ParrillaResponse>>> login(@RequestBody ParrillaRequest request) {
        try {
            var listaParrillasDisponibles = parrillaService.listarParrillasDisponibles(request);

            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(new ApiResponse<>(
                            HttpStatus.CREATED.value(),
                            "Listado de parrillas disponibles obtenido correctamente",
                            listaParrillasDisponibles
                    ));
        } catch (IllegalArgumentException e) {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(new ApiResponse<>(204, e.getMessage(), null));
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse<>(500, "Error interno del servidor", null));
        }
    }
}
