package delivery.pedido;

import delivery.cardapio.Combo;
import delivery.cardapio.Prato;
import delivery.cliente.Cliente;
import delivery.cliente.Endereco;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PedidoBuilderTest {

    // testes montagem do pedido

    @Test
    void deveRetornarExcecaoParaPedidoSemEndereco() {
        try {
            Pedido pedido = new PedidoBuilder()
                    .setCliente(new Cliente("cliente1"))
                    .addItem(new Prato("prato1", 25.0))
                    .build();
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Endereço inválido", e.getMessage());
        }
    }

    @Test
    void deveRetornarExcecaoParaPedidoSemItens() {
        try {
            Pedido pedido = new PedidoBuilder()
                    .setCliente(new Cliente("cliente1"))
                    .setEndereco(new Endereco("rua1", 100))
                    .build();
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Pedido sem itens", e.getMessage());
        }
    }

    @Test
    void deveRetornarExcecaoParaPedidoSemCliente() {
        try {
            Pedido pedido = new PedidoBuilder()
                    .setEndereco(new Endereco("rua1", 100))
                    .addItem(new Prato("prato1", 25.0))
                    .build();
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Pedido sem cliente", e.getMessage());
        }
    }

    @Test
    void deveRetornarPedidoValido() {
        Combo combo = new Combo("combo1");
        combo.addItem(new Prato("prato1", 25.0));
        combo.addItem(new Prato("prato2", 8.0));

        Pedido pedido = new PedidoBuilder()
                .setCliente(new Cliente("cliente1"))
                .setDescricao("pedido1")
                .setEndereco(new Endereco("rua1", 100))
                .addItem(combo)
                .addItem(new Prato("prato3", 12.0))
                .build();

        assertEquals(2, pedido.getItens().size());
        assertEquals(45.0, pedido.getValorItens());
        assertEquals(PedidoRealizado.getInstance(), pedido.getEstado());
    }
}
