package delivery.cardapio;

import java.util.ArrayList;
import java.util.List;

public class Combo extends ItemCardapio {

    private List<ItemCardapio> itens;

    public Combo(String nome) {
        super(nome);
        this.itens = new ArrayList<ItemCardapio>();
    }

    public void addItem(ItemCardapio item) {
        this.itens.add(item);
    }

    @Override
    public double getPreco() {
        double total = 0;
        for (ItemCardapio item : itens) {
            total += item.getPreco();
        }
        return total;
    }

    @Override
    public String getItemCardapio() {
        String saida = "";
        saida = "Combo: " + this.getNome() + "\n";
        for (ItemCardapio item : itens) {
            saida += item.getItemCardapio();
        }
        return saida;
    }
}
