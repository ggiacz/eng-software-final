package delivery.pagamento;

import delivery.cardapio.Prato;
import delivery.cliente.Cliente;
import delivery.cliente.Endereco;
import delivery.pedido.Pedido;
import delivery.pedido.PedidoBuilder;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PagamentoTest {

    Pedido pedido;

    @BeforeEach
    void setUp() {
        pedido = new PedidoBuilder()
                .setCliente(new Cliente("cliente1"))
                .setDescricao("pedido1")
                .setEndereco(new Endereco("rua1", 100))
                .addItem(new Prato("prato1", 45.0))
                .setEntrega("Moto")
                .setDistancia(10.0)
                .build();
    }

    // testes formas de pagamento

    @Test
    void deveCalcularPagamentoPix() {
        pedido.setPagamento(new PagamentoPix());
        assertEquals(60.0, pedido.getValorTotal(), 0.01);
    }

    @Test
    void deveCalcularPagamentoCartao() {
        pedido.setPagamento(new PagamentoCartao());
        assertEquals(63.0, pedido.getValorTotal(), 0.01);
    }

    @Test
    void deveCalcularPagamentoDinheiro() {
        pedido.setPagamento(new PagamentoDinheiro());
        assertEquals(57.0, pedido.getValorTotal(), 0.01);
    }

    @Test
    void deveAlterarEstrategiaDePagamento() {
        pedido.setPagamento(new PagamentoPix());
        assertEquals(60.0, pedido.getValorTotal(), 0.01);

        pedido.setPagamento(new PagamentoCartao());
        assertEquals(63.0, pedido.getValorTotal(), 0.01);
    }

    @Test
    void naoDeveCalcularTotalSemPagamento() {
        try {
            pedido.getValorTotal();
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Pedido sem pagamento", e.getMessage());
        }
    }

    @Test
    void naoDeveCalcularTotalSemEntrega() {
        try {
            Pedido pedido2 = new PedidoBuilder()
                    .setCliente(new Cliente("cliente2"))
                    .setEndereco(new Endereco("rua2", 200))
                    .addItem(new Prato("prato1", 45.0))
                    .setPagamento(new PagamentoPix())
                    .build();
            pedido2.getValorTotal();
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Pedido sem entrega", e.getMessage());
        }
    }
}
