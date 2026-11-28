package delivery;

import java.util.ArrayList;
import java.util.List;

public class PedidoBuilder {

    private Cliente cliente;
    private String descricao;
    private Endereco endereco;
    private List<ItemCardapio> itens = new ArrayList<ItemCardapio>();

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

    public PedidoBuilder addItem(ItemCardapio item) {
        this.itens.add(item);
        return this;
    }
}
