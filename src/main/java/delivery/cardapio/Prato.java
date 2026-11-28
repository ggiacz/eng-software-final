package delivery.cardapio;

public class Prato extends ItemCardapio {

    private double preco;

    public Prato(String nome, double preco) {
        super(nome);
        this.preco = preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    @Override
    public double getPreco() {
        return preco;
    }

    @Override
    public String getItemCardapio() {
        return "Prato: " + this.getNome() + " - preço: " + this.preco + "\n";
    }
}
