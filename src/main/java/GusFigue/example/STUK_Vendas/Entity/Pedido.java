package GusFigue.example.STUK_Vendas.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;

import static GusFigue.example.STUK_Vendas.Entity.StatusPedido.PENDENTE;

@Entity(name = "Pedido")
@Table(name = "Pedido")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long pedidoId;

    private Long clienteId;

    private String endereco;

    private String codigoRatreio;

    private StatusPedido statusPedido;

    private BigDecimal valorTotal;

    private int quantItens;

    @OneToMany(mappedBy = "itensPedidoId", cascade = CascadeType.ALL)
    public List<ItensPedido> itensPedidos;

    public String motivoCancelamento;


    private void permiteEdicao() {
        if (this.statusPedido != PENDENTE) {
            throw new IllegalStateException(
               "Itens só pedem ser alterados com pedido pendente"
            );
        }
    }
}