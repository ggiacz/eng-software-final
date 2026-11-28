package delivery.reembolso;

public class AprovadorSupervisor extends Aprovador {

    public AprovadorSupervisor(Aprovador superior) {
        setAprovadorSuperior(superior);
    }

    public String getDescricaoCargo() {
        return "Supervisor";
    }

    public double getValorMaximo() {
        return 200.0;
    }
}
