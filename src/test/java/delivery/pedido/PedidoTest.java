package delivery.pedido;

import delivery.cardapio.Prato;
import delivery.cliente.Cliente;
import delivery.cliente.Endereco;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PedidoTest {

    Pedido pedido;
    Cliente cliente;

    @BeforeEach
    void setUp() {
        cliente = new Cliente("cliente1");
        pedido = new Pedido(cliente);
        pedido.setDescricao("pedido1");
    }

    // testes estados do pedido

    @Test
    void deveIniciarPedidoComoRealizado() {
        assertEquals(PedidoRealizado.getInstance(), pedido.getEstado());
    }

    @Test
    void devePrepararPedidoRealizado() {
        assertTrue(pedido.preparar());
        assertEquals(PedidoEmPreparo.getInstance(), pedido.getEstado());
    }

    @Test
    void deveEnviarPedidoEmPreparo() {
        pedido.preparar();
        assertTrue(pedido.enviar());
        assertEquals(PedidoSaiuParaEntrega.getInstance(), pedido.getEstado());
    }

    @Test
    void deveEntregarPedidoQueSaiuParaEntrega() {
        pedido.preparar();
        pedido.enviar();
        assertTrue(pedido.entregar());
        assertEquals(PedidoEntregue.getInstance(), pedido.getEstado());
    }

    @Test
    void deveCancelarPedidoRealizado() {
        assertTrue(pedido.cancelar());
        assertEquals(PedidoCancelado.getInstance(), pedido.getEstado());
    }

    // nem foi preparado ainda, nao tem como entregar
    @Test
    void naoDeveEntregarPedidoRealizado() {
        assertFalse(pedido.entregar());
        assertEquals(PedidoRealizado.getInstance(), pedido.getEstado());
    }

    // motoboy ja saiu, nao cancela mais
    @Test
    void naoDeveCancelarPedidoQueSaiuParaEntrega() {
        pedido.preparar();
        pedido.enviar();
        assertFalse(pedido.cancelar());
        assertEquals(PedidoSaiuParaEntrega.getInstance(), pedido.getEstado());
    }

    @Test
    void naoDeveCriarPedidoSemCliente() {
        try {
            new Pedido(null);
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Pedido sem cliente", e.getMessage());
        }
    }

    // testes notificacao do cliente

    @Test
    void deveNotificarClienteAoPrepararPedido() {
        cliente.acompanhar(pedido);

        pedido.preparar();

        assertEquals(
                "cliente1, pedido atualizado: Pedido{descricao='pedido1', estado=Em Preparo}",
                cliente.getUltimaNotificacao()
        );
    }

    @Test
    void deveNotificarClienteAoEntregarPedido() {
        cliente.acompanhar(pedido);

        pedido.preparar();
        pedido.enviar();
        pedido.entregar();

        assertEquals(
                "cliente1, pedido atualizado: Pedido{descricao='pedido1', estado=Entregue}",
                cliente.getUltimaNotificacao()
        );
    }

    // cliente nao ta acompanhando, entao nao recebe nada
    @Test
    void naoDeveNotificarClienteNaoInscrito() {
        pedido.preparar();

        assertEquals(null, cliente.getUltimaNotificacao());
    }

    @Test
    void naoDeveNotificarClienteQuandoEstadoNaoMudar() {
        cliente.acompanhar(pedido);

        assertFalse(pedido.entregar());

        assertEquals(null, cliente.getUltimaNotificacao());
    }

    // testes historico do pedido

    // realizado, em preparo, saiu e entregue = 4
    @Test
    void deveGuardarHistoricoDeEstados() {
        pedido.preparar();
        pedido.enviar();
        pedido.entregar();
        assertEquals(4, pedido.getEstados().size());
    }

    // cancelou sem querer, volta pro em preparo
    @Test
    void deveRestaurarEstadoAnterior() {
        pedido.preparar();
        pedido.cancelar();
        pedido.restauraEstado(1);
        assertEquals(PedidoEmPreparo.getInstance(), pedido.getEstado());
    }

    @Test
    void deveDarErroIndiceInvalido() {
        try {
            pedido.restauraEstado(5);
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Índice inválido", e.getMessage());
        }
    }

    // testes repetir pedido

    @Test
    void deveClonarPedido() throws CloneNotSupportedException {
        pedido.setEndereco(new Endereco("rua1", 100));
        pedido.addItem(new Prato("prato1", 25.0));
        pedido.preparar();

        Pedido pedidoClone = pedido.clone();

        assertEquals("pedido1", pedidoClone.getDescricao());
        assertEquals(cliente, pedidoClone.getCliente());
        assertEquals(25.0, pedidoClone.getValorItens());
        assertEquals(PedidoRealizado.getInstance(), pedidoClone.getEstado());
        assertEquals(1, pedidoClone.getEstados().size());
    }

    @Test
    void naoDeveAlterarEnderecoDoOriginal() throws CloneNotSupportedException {
        pedido.setEndereco(new Endereco("rua1", 100));

        Pedido pedidoClone = pedido.clone();
        pedidoClone.getEndereco().setNumero(200);

        assertEquals("Endereco{rua='rua1', numero=100}", pedido.getEndereco().toString());
        assertEquals("Endereco{rua='rua1', numero=200}", pedidoClone.getEndereco().toString());
    }

    @Test
    void naoDeveAlterarItensDoOriginal() throws CloneNotSupportedException {
        pedido.addItem(new Prato("prato1", 25.0));

        Pedido pedidoClone = pedido.clone();
        pedidoClone.addItem(new Prato("prato2", 8.0));

        assertEquals(1, pedido.getItens().size());
        assertEquals(2, pedidoClone.getItens().size());
    }

    @Test
    void naoDeveNotificarClienteDoOriginalPeloClone() throws CloneNotSupportedException {
        cliente.acompanhar(pedido);

        Pedido pedidoClone = pedido.clone();
        pedidoClone.preparar();

        assertEquals(null, cliente.getUltimaNotificacao());
    }
}
