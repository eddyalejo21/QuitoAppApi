package ec.gob.epmmop.quitoapp.general.service;


import ec.gob.epmmop.quitoapp.general.dto.PlacetoPayRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class PlacetoPayClient {

    private final RestTemplate restTemplate = new RestTemplate();

    @Value("${placetopay.api.url}")
    private String placetoPayApiUrl;

    public Map<String, Object> crearSesion(PlacetoPayRequest request) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<PlacetoPayRequest> entity = new HttpEntity<>(request, headers);

        ResponseEntity<Map> response = restTemplate.postForEntity(
                placetoPayApiUrl,
                entity,
                Map.class
        );

        return response.getBody();
    }

    public Map<String, Object> consultarSesion(Map<String, Object> authWrapper, Integer requestId) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(authWrapper, headers);

        String url = String.format("%s/%d", placetoPayApiUrl, requestId);

        ResponseEntity<Map<String, Object>> response = restTemplate.exchange(
                url,
                HttpMethod.POST,
                entity,
                new ParameterizedTypeReference<Map<String, Object>>() {}
        );

        return response.getBody();
    }
}
