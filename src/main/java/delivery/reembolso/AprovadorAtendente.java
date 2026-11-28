package delivery.reembolso;

public class AprovadorAtendente extends Aprovador {

    public AprovadorAtendente(Aprovador superior) {
        setAprovadorSuperior(superior);
    }

    public String getDescricaoCargo() {
        return "Atendente";
    }

    public double getValorMaximo() {
        return 50.0;
    }
}
