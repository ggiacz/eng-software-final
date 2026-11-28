package delivery.pedido;

public class PedidoEmPreparo extends PedidoEstado {

    private PedidoEmPreparo() {
    }

    private static PedidoEmPreparo instance = new PedidoEmPreparo();

    public static PedidoEmPreparo getInstance() {
        return instance;
    }

    @Override
    public String getEstado() {
        return "Em Preparo";
    }

    @Override
    public boolean enviar(Pedido pedido) {
        pedido.setEstado(PedidoSaiuParaEntrega.getInstance());
        return true;
    }

    @Override
    public boolean cancelar(Pedido pedido) {
        pedido.setEstado(PedidoCancelado.getInstance());
        return true;
    }
}
