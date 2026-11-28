package delivery.pedido;

import delivery.cardapio.ItemCardapio;
import delivery.cliente.Cliente;
import delivery.cliente.Endereco;
import delivery.entrega.Entrega;
import delivery.entrega.EntregaFactory;
import delivery.pagamento.Pagamento;

import java.util.ArrayList;
import java.util.List;
import java.util.Observable;

public class Pedido extends Observable implements Cloneable {

    private String descricao;
    private Cliente cliente;
    private Endereco endereco;
    private List<ItemCardapio> itens = new ArrayList<ItemCardapio>();
    private Pagamento pagamento;
    private Entrega entrega;
    private double distancia;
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

    public Pagamento getPagamento() {
        return pagamento;
    }

    public void setPagamento(Pagamento pagamento) {
        this.pagamento = pagamento;
    }

    public Entrega getEntrega() {
        return entrega;
    }

    public void setEntrega(String tipo) {
        this.entrega = EntregaFactory.obterEntrega(tipo);
    }

    public double getDistancia() {
        return distancia;
    }

    public void setDistancia(double distancia) {
        this.distancia = distancia;
    }

    public double getValorEntrega() {
        if (entrega == null) {
            throw new IllegalArgumentException("Pedido sem entrega");
        }
        return entrega.calcular(this.distancia);
    }

    public double getValorTotal() {
        if (pagamento == null) {
            throw new IllegalArgumentException("Pedido sem pagamento");
        }
        return pagamento.calcular(this.getValorItens() + this.getValorEntrega());
    }

    @Override
    public Pedido clone() throws CloneNotSupportedException {
        Pedido pedidoClone = new Pedido(this.cliente);
        pedidoClone.descricao = this.descricao;
        if (this.endereco != null) {
            pedidoClone.endereco = this.endereco.clone();
        }
        pedidoClone.itens = new ArrayList<ItemCardapio>(this.itens);
        pedidoClone.pagamento = this.pagamento;
        pedidoClone.entrega = this.entrega;
        pedidoClone.distancia = this.distancia;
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
