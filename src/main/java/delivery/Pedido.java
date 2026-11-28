package delivery;

import java.util.ArrayList;
import java.util.List;
import java.util.Observable;

public class Pedido extends Observable implements Cloneable {

    private String descricao;
    private Cliente cliente;
    private Endereco endereco;
    private List<ItemCardapio> itens = new ArrayList<ItemCardapio>();
    private PedidoEstado estado;
    private List<PedidoEstado> memento = new ArrayList<PedidoEstado>();

    public Pedido(Cliente cliente) {
        if (cliente == null) {
            throw new IllegalArgumentException("Pedido sem cliente");
        }
        this.cliente = cliente;
        this.estado = PedidoRealizado.getInstance();
        this.memento.add(this.estado);
    }

    public void setEstado(PedidoEstado estado) {
        this.estado = estado;
        this.memento.add(this.estado);
        setChanged();
        notifyObservers();
    }

    public PedidoEstado getEstado() {
        return estado;
    }

    public String getNomeEstado() {
        return estado.getEstado();
    }

    public void restauraEstado(int indice) {
        if (indice < 0 || indice > this.memento.size() - 1) {
            throw new IllegalArgumentException("Índice inválido");
        }
        this.estado = this.memento.get(indice);
    }

    public List<PedidoEstado> getEstados() {
        return this.memento;
    }

    public boolean preparar() {
        return estado.preparar(this);
    }

    public boolean enviar() {
        return estado.enviar(this);
    }

    public boolean entregar() {
        return estado.entregar(this);
    }

    public boolean cancelar() {
        return estado.cancelar(this);
    }

    public Cliente getCliente() {
        return cliente;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }

    public void addItem(ItemCardapio item) {
        this.itens.add(item);
    }

    public List<ItemCardapio> getItens() {
        return itens;
    }

    public double getValorItens() {
        double total = 0;
        for (ItemCardapio item : itens) {
            total += item.getPreco();
        }
        return total;
    }

    @Override
    public Pedido clone() throws CloneNotSupportedException {
        Pedido pedidoClone = new Pedido(this.cliente);
        pedidoClone.descricao = this.descricao;
        if (this.endereco != null) {
            pedidoClone.endereco = this.endereco.clone();
        }
        pedidoClone.itens = new ArrayList<ItemCardapio>(this.itens);
        return pedidoClone;
    }

    @Override
    public String toString() {
        return "Pedido{" +
                "descricao='" + descricao + '\'' +
                ", estado=" + estado.getEstado() +
                '}';
    }
}
