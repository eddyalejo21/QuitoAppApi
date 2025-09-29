package ec.gob.epmmop.quitoapp.general.dto.records;

public record PaymentItemDto(
        PaymentAmount amount,
        String authorization
) {}
