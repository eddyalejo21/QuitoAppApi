package ec.gob.epmmop.quitoapp.general.dto.records;

import java.util.List;

public record VerifyDto(
        Integer requestId,
        StatusDto status,                 // top-level: status, message, date
        RequestDto request,               // request.buyer.email, request.payment.description
        List<PaymentItemDto> payment      // payment[0].amount.to.total/currency, authorization
) {}
