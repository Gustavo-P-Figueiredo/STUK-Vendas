package GusFigue.example.STUK_Vendas.Service;

import GusFigue.example.STUK_Vendas.DTO.CriarPedidoRequest;
import GusFigue.example.STUK_Vendas.DTO.PedidoDTO;
import GusFigue.example.STUK_Vendas.DTO.PegarProdutoRequest;
import GusFigue.example.STUK_Vendas.Entity.ItensPedido;
import GusFigue.example.STUK_Vendas.Entity.Pedido;
import GusFigue.example.STUK_Vendas.Entity.StatusPedido;
import GusFigue.example.STUK_Vendas.Repository.PedidoRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.constraints.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class PedidoService {

    @Autowired
    private PedidoRepository pedidoRepository;

    private PedidoDTO toDTO(Pedido pedido) {
        return new PedidoDTO(
                pedido.getPedidoId(),
                pedido.getClienteId(),
                pedido.getEndereco(),
                pedido.getTipoPedido(),
                pedido.getStatusPedido(),
                pedido.getValorTotal(),
                pedido.getQuantItens(),
                pedido.getItensPedidos(),
                pedido.getMotivoCancelamento());
    }

    private ItensPedido montarItem(PegarProdutoRequest request, Pedido pedido) {
        BigDecimal precoAtual = buscarPrecoAtual(request.produtoId()); // hoje placeholder, depois consulta o snapshot

        ItensPedido item = new ItensPedido();
        item.setProdutoId(request.produtoId());
        item.setQuantidade(request.quantidade());
        item.setValor(precoAtual);
        item.setPedido(pedido);
        return item;
    }

    private BigDecimal buscarPrecoAtual(@NotNull Long aLong) {
        return null;
    }

    public Page<PedidoDTO> listarPedidos(int numeroPagina, int tamanho) {
        Pageable pageable = PageRequest.of(numeroPagina, tamanho);
        return pedidoRepository.findAll(pageable).map(this::toDTO);
    }

    public PedidoDTO buscarPedido(Long pedidoId){
        return toDTO(pedidoRepository.findById(pedidoId)
                .orElseThrow(() -> new EntityNotFoundException("Pedido não encontrado")));
    }

    public PedidoDTO criarPedido(CriarPedidoRequest dto) {
        Pedido pedido = new Pedido();

        pedido.setClienteId(dto.clienteId());
        pedido.setEndereco(dto.endereco());
        pedido.setTipoPedido(dto.tipoPedido());
        pedido.setStatusPedido(StatusPedido.PENDENTE);

        List<ItensPedido> itens = dto.itensPedido().stream()
                .map(item -> montarItem(item, pedido))
                .toList();

        BigDecimal valorTotal = itens.stream()
                .map(i -> i.getValor().multiply(BigDecimal.valueOf(i.getQuantidade())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        pedido.setItensPedidos(itens);
        pedido.setValorTotal(valorTotal);
        pedido.setQuantItens(itens.stream().mapToInt(ItensPedido::getQuantidade).sum());


        return toDTO(pedidoRepository.save(pedido));
    }


}
