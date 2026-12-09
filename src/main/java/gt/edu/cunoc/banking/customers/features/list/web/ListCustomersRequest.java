package gt.edu.cunoc.banking.customers.features.list.web;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

// Parámetros de consulta del listado; los que faltan toman su valor por defecto en el WebMapper.
public record ListCustomersRequest(
    @Size(max = 120, message = "El filtro por nombre admite como máximo 120 caracteres")
    String name,

    @Min(value = 0, message = "La página debe ser 0 o mayor")
    Integer page,

    @Min(value = 1, message = "El tamaño de página debe ser al menos 1")
    @Max(value = 100, message = "El tamaño de página debe ser como máximo 100")
    Integer size,

    @Pattern(regexp = "(id|name),(asc|desc)",
        message = "El orden debe ser id o name, seguido de asc o desc (por ejemplo, name,asc)")
    String sort) {
}
