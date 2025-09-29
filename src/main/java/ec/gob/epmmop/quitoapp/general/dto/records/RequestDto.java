package ec.gob.epmmop.quitoapp.general.dto.records;

public record RequestDto(
        BuyerDto buyer,
        RequestPaymentDto payment
) {}
