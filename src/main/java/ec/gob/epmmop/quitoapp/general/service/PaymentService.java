package ec.gob.epmmop.quitoapp.general.service;

import ec.gob.epmmop.quitoapp.general.dto.PaymentRequest;
import ec.gob.epmmop.quitoapp.general.dto.PlacetoPayRequest;
import ec.gob.epmmop.quitoapp.general.repository.ParametrosRepository;
import ec.gob.epmmop.quitoapp.security.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.*;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final UsuarioRepository usuarioRepository;
    private final ParametrosRepository parametrosRepository;

    private static final BigDecimal IVA_RATE = new BigDecimal("0.15");
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");

    public PlacetoPayRequest buildPlacetoPayRequest(PaymentRequest request) {
        var usuario = usuarioRepository.findByUsuCorreo(request.getCorreo())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        var parametros = parametrosRepository.findByPrmSecuencial(1);

        BigDecimal precio = BigDecimal.valueOf(request.getPrecio());
        BigDecimal baseImponible = calcularBaseImponible(precio);
        BigDecimal iva = calcularIva(precio);
        String codigoReferencia = generarReferencia(request.getCodigoServicio());
        String seed = OffsetDateTime.now(ZoneOffset.of("-05:00")).toString();
        String nonce = UUID.randomUUID().toString().replace("-", "").substring(0, 10);
        Map<String, String> nombres = separarNombreApellido(usuario.getPersona().getPerNombre());

        String secretKey = parametros.getPrmSecretKey();
        String tranKey = generarTranKey(nonce, seed, secretKey);

        Map<String, Object> auth = new LinkedHashMap<>();
        auth.put("login", parametros.getPrmLogin());
        auth.put("tranKey", tranKey);
        auth.put("nonce", Base64.getEncoder().encodeToString(nonce.getBytes(StandardCharsets.UTF_8)));
        auth.put("seed", seed);

        // taxes
        Map<String, Object> tax = Map.of(
                "kind", "valueAddedTax",
                "base", baseImponible,
                "amount", iva
        );

        PlacetoPayRequest.PaymentData paymentData = new PlacetoPayRequest.PaymentData();
        paymentData.setReference(codigoReferencia);
        paymentData.setDescription(request.getNombreServicio());

        PlacetoPayRequest.Amount amount = new PlacetoPayRequest.Amount();
        amount.setTaxes(List.of(tax));
        amount.setCurrency("USD");
        amount.setTotal(precio);

        paymentData.setAmount(amount);

        PlacetoPayRequest.Buyer buyer = new PlacetoPayRequest.Buyer();
        buyer.setName(nombres.get("nombre"));
        buyer.setSurname(nombres.get("apellido"));
        buyer.setDocument(usuario.getPersona().getPerIdentificacion());
        buyer.setEmail(usuario.getUsuCorreo());
        buyer.setDocumentType("CI");
        buyer.setMobile(usuario.getPersona().getPerTelefono());

        PlacetoPayRequest placetoPayRequest = new PlacetoPayRequest();
        placetoPayRequest.setLocale("es_EC");
        placetoPayRequest.setAuth(auth);
        placetoPayRequest.setPayment(paymentData);
        placetoPayRequest.setBuyer(buyer);
        placetoPayRequest.setExpiration(LocalDateTime.now().plusMinutes(10).toString());
        placetoPayRequest.setReturnUrl(parametros.getPrmUrlReturn());
        placetoPayRequest.setCancelUrl(parametros.getPrmUrlCancel());
        placetoPayRequest.setIpAddress(request.getIp());
        placetoPayRequest.setUserAgent("PlacetoPay Sandbox");

        System.out.println(placetoPayRequest);

        return placetoPayRequest;
    }

    public Map<String, Object> buildPlacetoPayVerificationRequest(Integer request) {
        var parametros = parametrosRepository.findByPrmSecuencial(1);

        String seed = OffsetDateTime.now(ZoneOffset.of("-05:00")).toString();
        String noncePlain = UUID.randomUUID().toString().replace("-", "").substring(0, 10);
        String nonce = Base64.getEncoder().encodeToString(noncePlain.getBytes(StandardCharsets.UTF_8));

        String tranKey = generarTranKey(noncePlain, seed, parametros.getPrmSecretKey());

        Map<String, Object> auth = new LinkedHashMap<>();
        auth.put("login", parametros.getPrmLogin());
        auth.put("tranKey", tranKey);
        auth.put("nonce", nonce);
        auth.put("seed", seed);

        System.out.println("JSON para consultar Session" + auth);

        return Map.of("auth", auth);
    }

    public BigDecimal calcularBaseImponible(BigDecimal precio) {
        BigDecimal divisor = BigDecimal.ONE.add(IVA_RATE);
        return precio.divide(divisor, 2, RoundingMode.HALF_UP);
    }

    public BigDecimal calcularIva(BigDecimal precio) {
        BigDecimal base = calcularBaseImponible(precio);
        return precio.subtract(base).setScale(2, RoundingMode.HALF_UP);
    }

    public String generarReferencia(String servicio) {
        String fecha = LocalDateTime.now().format(FORMATTER);
        String random = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        return servicio + "-" + fecha + "-" + random;
    }

    private Map<String, String> separarNombreApellido(String nombreCompleto) {
        // Normalizamos y separamos por espacios
        String[] partes = nombreCompleto.trim().split("\\s+");

        if (partes.length == 1) {
            // Caso raro: solo un nombre
            return Map.of("nombre", partes[0], "apellido", "");
        }

        // Detectar si la segunda palabra es un conector típico
        List<String> conectores = List.of("de", "del", "la", "las", "los");

        String nombre;
        String apellido;

        if (partes.length >= 3 && conectores.contains(partes[1].toLowerCase())) {
            // Ejemplo: "Maria del Carmen Trejo Mejia"
            // nombres = primeras 3 palabras
            nombre = partes[0] + " " + partes[1] + " " + partes[2];
            // apellidos = el resto
            apellido = String.join(" ", Arrays.copyOfRange(partes, 3, partes.length));
        } else {
            // Caso estándar: primeras 2 palabras nombres, el resto apellidos
            nombre = partes[0] + " " + partes[1];
            apellido = String.join(" ", Arrays.copyOfRange(partes, 2, partes.length));
        }

        return Map.of("nombre", nombre, "apellido", apellido);
    }

    private String generarTranKey(String nonce, String seed, String secretKey) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            String toHash = nonce + seed + secretKey;
            byte[] hash = md.digest(toHash.getBytes(StandardCharsets.UTF_8));
            return Base64.getEncoder().encodeToString(hash);
        } catch (Exception e) {
            throw new RuntimeException("Error generando tranKey", e);
        }
    }

}
