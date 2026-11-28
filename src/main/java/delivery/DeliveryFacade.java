package delivery;

public class DeliveryFacade {

    public static Pedido realizarPedido(Cliente cliente, Endereco endereco, ItemCardapio item,
                                        String tipoEntrega, double distancia, Pagamento pagamento) {
        Pedido pedido = new PedidoBuilder()
                .setCliente(cliente)
                .setEndereco(endereco)
                .addItem(item)
                .setEntrega(tipoEntrega)
                .setDistancia(distancia)
                .setPagamento(pagamento)
                .build();
        cliente.acompanhar(pedido);
        return pedido;
    }

    public static Pedido repetirPedido(Pedido pedido) throws CloneNotSupportedException {
        Pedido novoPedido = pedido.clone();
        novoPedido.getCliente().acompanhar(novoPedido);
        return novoPedido;
    }

    public static String solicitarReembolso(Pedido pedido) {
        if (pedido.getEstado() != PedidoCancelado.getInstance()) {
            return "Pedido não cancelado";
        }
        Aprovador gerente = new AprovadorGerente(null);
        Aprovador supervisor = new AprovadorSupervisor(gerente);
        Aprovador atendente = new AprovadorAtendente(supervisor);
        return atendente.aprovarReembolso(pedido);
    }
}
