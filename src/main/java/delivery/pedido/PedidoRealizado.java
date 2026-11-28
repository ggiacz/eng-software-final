package delivery.pedido;

public class PedidoRealizado extends PedidoEstado {

    private PedidoRealizado() {
    }

    private static PedidoRealizado instance = new PedidoRealizado();

    public static PedidoRealizado getInstance() {
        return instance;
    }

    @Override
    public String getEstado() {
        return "Realizado";
    }

    @Override
    public boolean preparar(Pedido pedido) {
        pedido.setEstado(PedidoEmPreparo.getInstance());
        return true;
    }

    @Override
    public boolean cancelar(Pedido pedido) {
        pedido.setEstado(PedidoCancelado.getInstance());
        return true;
    }
}
