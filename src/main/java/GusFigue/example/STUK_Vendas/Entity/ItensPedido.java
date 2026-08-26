package GusFigue.example.STUK_Vendas.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity(name = "ItensPedido")
@Table(name = "ItensPedido")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ItensPedido {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long itensPedidoId;

    private Long produtoId;

    private BigDecimal valor;

    private int quantidade;

    @ManyToOne()
    @JoinColumn(name = "pedidoId")
    private Pedido pedido;
}

