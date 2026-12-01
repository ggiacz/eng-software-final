package delivery;

import delivery.cardapio.Combo;
import delivery.cardapio.Prato;
import delivery.cliente.Cliente;
import delivery.cliente.Endereco;
import delivery.pagamento.PagamentoPix;
import delivery.pedido.Pedido;
import delivery.pedido.PedidoRealizado;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DeliveryFacadeTest {

    Cliente cliente;
    Endereco endereco;
    Combo combo;

    @BeforeEach
    void setUp() {
        cliente = new Cliente("cliente1");
        endereco = new Endereco("rua1", 100);
        combo = new Combo("combo1");
        combo.addItem(new Prato("prato1", 25.0));
        combo.addItem(new Prato("prato2", 20.0));
    }

    // testes fluxo do delivery

    @Test
    void deveRealizarPedido() {
        Pedido pedido = DeliveryFacade.realizarPedido(cliente, endereco, combo, "Moto", 10.0, new PagamentoPix());

        assertEquals(PedidoRealizado.getInstance(), pedido.getEstado());
        assertEquals(60.0, pedido.getValorTotal(), 0.01);
    }

    @Test
    void deveClienteAcompanharPedidoRealizado() {
        Pedido pedido = DeliveryFacade.realizarPedido(cliente, endereco, combo, "Moto", 10.0, new PagamentoPix());
        pedido.setDescricao("pedido1");

        pedido.preparar();

        assertEquals(
                "cliente1, pedido atualizado: Pedido{descricao='pedido1', estado=Em Preparo}",
                cliente.getUltimaNotificacao()
        );
    }

    @Test
    void deveRetornarExcecaoParaEntregaInexistente() {
        try {
            DeliveryFacade.realizarPedido(cliente, endereco, combo, "Drone", 10.0, new PagamentoPix());
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Entrega inexistente", e.getMessage());
        }
    }

    @Test
    void deveRepetirPedido() throws CloneNotSupportedException {
        Pedido pedido = DeliveryFacade.realizarPedido(cliente, endereco, combo, "Moto", 10.0, new PagamentoPix());
        pedido.preparar();
        pedido.enviar();
        pedido.entregar();

        Pedido novoPedido = DeliveryFacade.repetirPedido(pedido);

        assertEquals(PedidoRealizado.getInstance(), novoPedido.getEstado());
        assertEquals(57.0, novoPedido.getValorTotal(), 0.01);
    }

    @Test
    void deveClienteAcompanharPedidoRepetido() throws CloneNotSupportedException {
        Pedido pedido = DeliveryFacade.realizarPedido(cliente, endereco, combo, "Moto", 10.0, new PagamentoPix());
        Pedido novoPedido = DeliveryFacade.repetirPedido(pedido);
        novoPedido.setDescricao("pedido2");

        novoPedido.cancelar();

        assertEquals(
                "cliente1, pedido atualizado: Pedido{descricao='pedido2', estado=Cancelado}",
                cliente.getUltimaNotificacao()
        );
    }

    @Test
    void deveAprovarReembolsoDePedidoCancelado() {
        Pedido pedido = DeliveryFacade.realizarPedido(cliente, endereco, combo, "Moto", 10.0, new PagamentoPix());
        pedido.cancelar();

        assertEquals("Supervisor", DeliveryFacade.solicitarReembolso(pedido));
    }

    @Test
    void naoDeveAprovarReembolsoDePedidoNaoCancelado() {
        Pedido pedido = DeliveryFacade.realizarPedido(cliente, endereco, combo, "Moto", 10.0, new PagamentoPix());
        pedido.preparar();

        assertEquals("Pedido não cancelado", DeliveryFacade.solicitarReembolso(pedido));
    }
}
