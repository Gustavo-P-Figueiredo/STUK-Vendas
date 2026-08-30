package GusFigue.example.STUK_Vendas.DTO;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record PegarProdutoRequest(
        @NotNull
        Long produtoId,

        @Min(value = 1, message = "A quantidade deve ser pelo menos 1")
        int quantidade
) {}