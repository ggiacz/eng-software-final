package delivery.reembolso;

import delivery.cardapio.Prato;
import delivery.cliente.Cliente;
import delivery.cliente.Endereco;
import delivery.pagamento.PagamentoDinheiro;
import delivery.pedido.Pedido;
import delivery.pedido.PedidoBuilder;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AprovadorTest {

    AprovadorGerente gerente;
    AprovadorSupervisor supervisor;
    AprovadorAtendente atendente;

    @BeforeEach
    void setUp() {
        gerente = new AprovadorGerente(null);
        supervisor = new AprovadorSupervisor(gerente);
        atendente = new AprovadorAtendente(supervisor);
    }

    Pedido criarPedido(double valor) {
        return new PedidoBuilder()
                .setCliente(new Cliente("cliente1"))
                .setEndereco(new Endereco("rua1", 100))
                .addItem(new Prato("prato1", valor))
                .setEntrega("Retirada")
                .setPagamento(new PagamentoDinheiro())
                .build();
    }

    // testes aprovacao de reembolso

    @Test
    void deveRetornarAtendenteParaReembolsoPequeno() {
        assertEquals("Atendente", atendente.aprovarReembolso(criarPedido(30.0)));
    }

    @Test
    void deveRetornarAtendenteParaReembolsoNoLimite() {
        assertEquals("Atendente", atendente.aprovarReembolso(criarPedido(50.0)));
    }

    @Test
    void deveRetornarSupervisorParaReembolsoMedio() {
        assertEquals("Supervisor", atendente.aprovarReembolso(criarPedido(150.0)));
    }

    @Test
    void deveRetornarGerenteParaReembolsoGrande() {
        assertEquals("Gerente", atendente.aprovarReembolso(criarPedido(800.0)));
    }

    @Test
    void deveRetornarSemAprovacaoParaReembolsoMuitoGrande() {
        assertEquals("Sem aprovação", atendente.aprovarReembolso(criarPedido(5000.0)));
    }

    @Test
    void deveComecarDiretoPeloSupervisor() {
        assertEquals("Supervisor", supervisor.aprovarReembolso(criarPedido(30.0)));
    }
}
