package dsv.java.ProductClean.core.domain;

import java.time.LocalDate;

public record Product(
        Long id,
        String identidicador,
        String nomeProduto,
        LocalDate validade,
        int quantidade,
        double preco
)
{ }