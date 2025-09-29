package ec.gob.epmmop.quitoapp.parques.controller;

import ec.gob.epmmop.quitoapp.config.ApiResponse;
import ec.gob.epmmop.quitoapp.parques.dto.ParqueResponse;
import ec.gob.epmmop.quitoapp.parques.service.ParqueService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/parks")
@RequiredArgsConstructor
public class ParqueController {

    private final ParqueService parqueService;

    @GetMapping("/listParksBBQ")
    public ResponseEntity<ApiResponse<List<ParqueResponse>>> listarParquesBBQ(){
        try {
            var lista = parqueService.listarParquesBBQ();

            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(new ApiResponse<>(
                            HttpStatus.OK.value(),
                            "Listado de parques con parillas obtenido correctamente",
                            lista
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
