package GusFigue.example.STUK_Vendas.DTO;

import GusFigue.example.STUK_Vendas.Entity.ItensPedido;
import GusFigue.example.STUK_Vendas.Entity.StatusPedido;
import GusFigue.example.STUK_Vendas.Entity.TipoPedido;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.util.List;

public record PedidoDTO(Long pedidoId,
                        @NotNull
                        Long clienteId,

                        @NotNull
                        String endereco,

                        @NotNull
                        TipoPedido tipoPedido,

                        @NotNull
                        StatusPedido statusPedido,

                        @NotNull
                        @Positive(message = "O preço deve ser maior que zero")
                        BigDecimal valorTotal,

                        @NotNull
                        @Min(value = 1, message = "A quantidade deve ser pelo menos 1")
                        int quantItens,

                        @NotNull
                        List<ItensPedido> itensPedido,

                        String motivoCancelamento) {}
