package delivery;

public class Configuracao {

    private Configuracao() {};
    private static Configuracao instance = new Configuracao();
    public static Configuracao getInstance() {
        return instance;
    }

    private String nomeApp;
    private double taxaServico;

    public String getNomeApp() {
        return nomeApp;
    }

    public void setNomeApp(String nomeApp) {
        this.nomeApp = nomeApp;
    }

    public double getTaxaServico() {
        return taxaServico;
    }

    public void setTaxaServico(double taxaServico) {
        this.taxaServico = taxaServico;
    }
}
