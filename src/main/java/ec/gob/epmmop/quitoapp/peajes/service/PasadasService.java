package ec.gob.epmmop.quitoapp.peajes.service;

import ec.gob.epmmop.quitoapp.parques.dto.ParqueResponse;
import ec.gob.epmmop.quitoapp.parques.model.Parque;
import ec.gob.epmmop.quitoapp.peajes.dto.PasadaDto;
import ec.gob.epmmop.quitoapp.peajes.dto.PasadasResponse;
import ec.gob.epmmop.quitoapp.peajes.model.Pasadas;
import ec.gob.epmmop.quitoapp.peajes.repository.PasadasRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PasadasService {

    private final PasadasRepository pasadasRepository;

    public PasadasResponse obtenerPasadasPorPlaca(String placa) {
        var lista = pasadasRepository.findByPasPlaca(placa);

        if (lista.isEmpty()) {
            throw new IllegalArgumentException("No existen pasadas postpago para la placa consultada: " + placa);
        }

        // Convertir entidades -> DTOs
        var listaDto = lista.stream()
                .map(p -> new PasadaDto(
                        p.getPasSecuencial(),
                        p.getPasPlaca(),
                        p.getPasSentido(),
                        p.getPasTipo(),
                        p.getPasValor(),
                        p.getPasFecha()
                ))
                .toList();

        Integer cantidad = listaDto.size();
        double total = cantidad * 0.40; // lógica de negocio

        return new PasadasResponse(
                placa,
                cantidad,
                total,
                listaDto
        );
    }
}
