package ec.gob.epmmop.quitoapp.general.dto.records;

public record FieldDto(
        String keyword,
        String value // Jackson convierte números/objetos simples a String sin drama
) {}
