package delivery.entrega;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EntregaFactoryTest {

    // testes tipos de entrega

    @Test
    void deveRetornarEntregaMoto() {
        Entrega entrega = EntregaFactory.obterEntrega("Moto");
        assertTrue(entrega instanceof EntregaMoto);
    }

    @Test
    void deveRetornarEntregaBicicleta() {
        Entrega entrega = EntregaFactory.obterEntrega("Bicicleta");
        assertTrue(entrega instanceof EntregaBicicleta);
    }

    @Test
    void deveRetornarExcecaoParaEntregaInexistente() {
        try {
            Entrega entrega = EntregaFactory.obterEntrega("Drone");
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Entrega inexistente", e.getMessage());
        }
    }

    @Test
    void deveRetornarExcecaoParaEntregaAbstrata() {
        try {
            Entrega entrega = EntregaFactory.obterEntrega("Base");
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Entrega inexistente", e.getMessage());
        }
    }

    @Test
    void deveRetornarExcecaoParaEntregaInvalida() {
        try {
            Entrega entrega = EntregaFactory.obterEntrega("Factory");
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Entrega inválida", e.getMessage());
        }
    }
}
