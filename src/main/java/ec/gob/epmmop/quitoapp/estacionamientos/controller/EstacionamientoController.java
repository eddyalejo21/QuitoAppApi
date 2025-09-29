package ec.gob.epmmop.quitoapp.estacionamientos.controller;

import ec.gob.epmmop.quitoapp.config.ApiResponse;
import ec.gob.epmmop.quitoapp.estacionamientos.dto.EstacionamientoResponse;
import ec.gob.epmmop.quitoapp.estacionamientos.dto.GrupoEstacionamientoResponse;
import ec.gob.epmmop.quitoapp.estacionamientos.model.GrupoEstacionamiento;
import ec.gob.epmmop.quitoapp.estacionamientos.service.EstacionamientoService;
import ec.gob.epmmop.quitoapp.estacionamientos.service.GrupoEstacionamientoService;
import ec.gob.epmmop.quitoapp.security.dto.LoginResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/parkings")
@RequiredArgsConstructor
public class EstacionamientoController {

    private final GrupoEstacionamientoService grupoEstacionamientoService;
    private final EstacionamientoService estacionamientoService;

    @GetMapping("/listGroups")
    public ResponseEntity<ApiResponse<List<GrupoEstacionamientoResponse>>> listarGrupoEstacionamientos() {
        try {
            var lista = grupoEstacionamientoService.listarGrupoEstacionamientos();

            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(new ApiResponse<>(
                            HttpStatus.OK.value(),
                            "Listado de grupos de estacionamiento obtenido correctamente",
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

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<List<EstacionamientoResponse>>> listarEstacionamientos(@PathVariable("id") Integer grupoId) {
        try {
            var lista = estacionamientoService.listarByGrupoEstacionamiento(grupoId);

            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(new ApiResponse<>(
                            HttpStatus.OK.value(),
                            "Listado de estacionamiento obtenido correctamente",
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
