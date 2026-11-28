package delivery.pedido;

public class PedidoSaiuParaEntrega extends PedidoEstado {

    private PedidoSaiuParaEntrega() {
    }

    private static PedidoSaiuParaEntrega instance = new PedidoSaiuParaEntrega();

    public static PedidoSaiuParaEntrega getInstance() {
        return instance;
    }

    @Override
    public String getEstado() {
        return "Saiu para Entrega";
    }

    @Override
    public boolean entregar(Pedido pedido) {
        pedido.setEstado(PedidoEntregue.getInstance());
        return true;
    }
}
