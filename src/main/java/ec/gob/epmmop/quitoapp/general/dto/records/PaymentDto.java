package ec.gob.epmmop.quitoapp.general.dto.records;

public record PaymentDto(
        PaymentAmount amount,
        String authorization
) {}
