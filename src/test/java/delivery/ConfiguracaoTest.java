package delivery;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ConfiguracaoTest {

    // testes configuracao do app

    @Test
    void deveRetornarMesmaInstancia() {
        assertSame(Configuracao.getInstance(), Configuracao.getInstance());
    }

    @Test
    void deveRetornarNomeApp() {
        Configuracao.getInstance().setNomeApp("app1");
        assertEquals("app1", Configuracao.getInstance().getNomeApp());
    }

    @Test
    void deveRetornarTaxaServico() {
        Configuracao.getInstance().setTaxaServico(0.1);
        assertEquals(0.1, Configuracao.getInstance().getTaxaServico());
        Configuracao.getInstance().setTaxaServico(0.0);
    }
}
