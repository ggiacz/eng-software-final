package delivery.cardapio;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ItemCardapioTest {

    // testes pratos e combos

    @Test
    void deveRetornarPrecoDoPrato() {
        Prato prato = new Prato("prato1", 25.0);
        assertEquals(25.0, prato.getPreco());
    }

    @Test
    void deveSomarPrecoDoCombo() {
        Combo combo = new Combo("combo1");
        combo.addItem(new Prato("prato1", 25.0));
        combo.addItem(new Prato("prato2", 8.0));
        assertEquals(33.0, combo.getPreco());
    }

    @Test
    void deveSomarPrecoDeComboDentroDeCombo() {
        Combo combo1 = new Combo("combo1");
        combo1.addItem(new Prato("prato1", 25.0));
        combo1.addItem(new Prato("prato2", 8.0));

        Combo combo2 = new Combo("combo2");
        combo2.addItem(combo1);
        combo2.addItem(new Prato("prato3", 12.0));

        assertEquals(45.0, combo2.getPreco());
    }

    @Test
    void deveRetornarEstruturaDoCombo() {
        Combo combo1 = new Combo("combo1");
        combo1.addItem(new Prato("prato1", 25.0));
        combo1.addItem(new Prato("prato2", 8.0));

        Combo combo2 = new Combo("combo2");
        combo2.addItem(combo1);
        combo2.addItem(new Prato("prato3", 12.0));

        assertEquals("Combo: combo2\n" +
                "Combo: combo1\n" +
                "Prato: prato1 - preço: 25.0\n" +
                "Prato: prato2 - preço: 8.0\n" +
                "Prato: prato3 - preço: 12.0\n", combo2.getItemCardapio());
    }

    @Test
    void deveRetornarZeroParaComboVazio() {
        Combo combo = new Combo("combo1");
        assertEquals(0.0, combo.getPreco());
    }
}
