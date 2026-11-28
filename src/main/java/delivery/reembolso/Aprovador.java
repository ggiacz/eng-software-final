package delivery.reembolso;

import delivery.pedido.Pedido;

public abstract class Aprovador {

    private Aprovador aprovadorSuperior;

    public Aprovador getAprovadorSuperior() {
        return aprovadorSuperior;
    }

    public void setAprovadorSuperior(Aprovador aprovadorSuperior) {
        this.aprovadorSuperior = aprovadorSuperior;
    }

    public abstract String getDescricaoCargo();

    public abstract double getValorMaximo();

    public String aprovarReembolso(Pedido pedido) {
        if (pedido.getValorTotal() <= getValorMaximo()) {
            return getDescricaoCargo();
        }
        else {
            if (aprovadorSuperior != null) {
                return aprovadorSuperior.aprovarReembolso(pedido);
            }
            else
            {
                return "Sem aprovação";
            }
        }
    }
}
