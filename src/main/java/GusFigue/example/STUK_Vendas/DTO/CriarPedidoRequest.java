package GusFigue.example.STUK_Vendas.DTO;

import GusFigue.example.STUK_Vendas.Entity.TipoPedido;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public record CriarPedidoRequest(@NotNull
                            Long clienteId,

                                     @NotNull
                            String endereco,

                                     @NotNull
                            TipoPedido tipoPedido,

                                     @NotEmpty(message = "O pedido precisa ter ao menos um item")
                            @Valid
                                 List<PegarProdutoRequest> itensPedido ) {}
