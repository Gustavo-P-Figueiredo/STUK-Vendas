package GusFigue.example.STUK_Vendas.Entity;

import java.util.Set;

public enum StatusPedido {

    PENDENTE(Set.of("AGUARDANDO_PGTO", "CANCELADO")),
    AGUARDANDO_PGTO(Set.of("PAGO", "CANCELADO")),
    PAGO(Set.of("EM_SEPARACAO", "CANCELADO")),
    EM_SEPARACAO(Set.of("ENVIADO", "CANCELADO")),
    ENVIADO(Set.of("ENTREGUE")),
    ENTREGUE(Set.of()),
    CANCELADO(Set.of());

    private final Set<String> transicoesPermitidas;

    StatusPedido(Set<String> transicoesPermitidas) {
        this.transicoesPermitidas = transicoesPermitidas;
    }

    public boolean podeTransicionarPara(StatusPedido novoStatus) {
        return transicoesPermitidas.contains(novoStatus.name());
    }

    public boolean isFinal() {
        return transicoesPermitidas.isEmpty();
    }
}

