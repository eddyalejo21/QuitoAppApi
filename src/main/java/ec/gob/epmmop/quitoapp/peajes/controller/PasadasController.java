package ec.gob.epmmop.quitoapp.peajes.controller;

import ec.gob.epmmop.quitoapp.config.ApiResponse;
import ec.gob.epmmop.quitoapp.parques.dto.ParqueResponse;
import ec.gob.epmmop.quitoapp.peajes.dto.PasadasResponse;
import ec.gob.epmmop.quitoapp.peajes.model.Pasadas;
import ec.gob.epmmop.quitoapp.peajes.service.PasadasService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/crossings")
@RequiredArgsConstructor
public class PasadasController {

    private final PasadasService pasadasService;

    @GetMapping("/listCrossings/{placa}")
    public ResponseEntity<ApiResponse<PasadasResponse>> listarPasadas(@PathVariable("placa") String placa) {
        try {
            var responseDto = pasadasService.obtenerPasadasPorPlaca(placa);

            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(new ApiResponse<>(
                            HttpStatus.OK.value(),
                            "Listado de pasadas obtenido correctamente",
                            responseDto
                    ));

        } catch (IllegalArgumentException e) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(404, e.getMessage(), null));

        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse<>(500, "Error interno del servidor", null));
        }
    }
}
