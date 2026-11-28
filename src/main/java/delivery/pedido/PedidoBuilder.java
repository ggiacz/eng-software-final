package delivery.pedido;

import delivery.cardapio.ItemCardapio;
import delivery.cliente.Cliente;
import delivery.cliente.Endereco;
import delivery.pagamento.Pagamento;

import java.util.ArrayList;
import java.util.List;

public class PedidoBuilder {

    private Cliente cliente;
    private String descricao;
    private Endereco endereco;
    private List<ItemCardapio> itens = new ArrayList<ItemCardapio>();
    private Pagamento pagamento;
    private String tipoEntrega;
    private double distancia;

    public Pedido build() {
        if (endereco == null) {
            throw new IllegalArgumentException("Endereço inválido");
        }
        if (itens.isEmpty()) {
            throw new IllegalArgumentException("Pedido sem itens");
        }
        Pedido pedido = new Pedido(cliente);
        pedido.setDescricao(descricao);
        pedido.setEndereco(endereco);
        for (ItemCardapio item : itens) {
            pedido.addItem(item);
        }
        pedido.setPagamento(pagamento);
        if (tipoEntrega != null) {
            pedido.setEntrega(tipoEntrega);
        }
        pedido.setDistancia(distancia);
        return pedido;
    }

    public PedidoBuilder setCliente(Cliente cliente) {
        this.cliente = cliente;
        return this;
    }

    public PedidoBuilder setDescricao(String descricao) {
        this.descricao = descricao;
        return this;
    }

    public PedidoBuilder setEndereco(Endereco endereco) {
        this.endereco = endereco;
        return this;
    }

    public PedidoBuilder setPagamento(Pagamento pagamento) {
        this.pagamento = pagamento;
        return this;
    }

    public PedidoBuilder setEntrega(String tipoEntrega) {
        this.tipoEntrega = tipoEntrega;
        return this;
    }

    public PedidoBuilder setDistancia(double distancia) {
        this.distancia = distancia;
        return this;
    }

    public PedidoBuilder addItem(ItemCardapio item) {
        this.itens.add(item);
        return this;
    }
}
