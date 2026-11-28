package delivery.entrega;

import delivery.Configuracao;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EntregaBaseTest {

    // testes calculo da entrega

    @Test
    void deveCalcularEntregaMotoPeloTemplate() {
        EntregaMoto entrega = new EntregaMoto();
        assertEquals(15.0, entrega.calcular(10.0), 0.01);
    }

    @Test
    void deveCalcularEntregaBicicletaPeloTemplate() {
        EntregaBicicleta entrega = new EntregaBicicleta();
        assertEquals(7.0, entrega.calcular(10.0), 0.01);
    }

    @Test
    void deveRetornarZeroParaRetirada() {
        EntregaRetirada entrega = new EntregaRetirada();
        assertEquals(0.0, entrega.calcular(10.0), 0.01);
    }

    @Test
    void deveAplicarTaxaServicoDaConfiguracao() {
        Configuracao.getInstance().setTaxaServico(0.1);
        EntregaMoto entrega = new EntregaMoto();
        assertEquals(16.5, entrega.calcular(10.0), 0.01);
        Configuracao.getInstance().setTaxaServico(0.0);
    }

    @Test
    void naoDeveCalcularComDistanciaNegativa() {
        try {
            EntregaMoto entrega = new EntregaMoto();
            entrega.calcular(-1.0);
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Distância inválida", e.getMessage());
        }
    }
}
