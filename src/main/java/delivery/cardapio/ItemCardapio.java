package delivery.cardapio;

public abstract class ItemCardapio {

    private String nome;

    public ItemCardapio(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public abstract double getPreco();

    public abstract String getItemCardapio();
}
