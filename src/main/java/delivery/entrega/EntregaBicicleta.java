package delivery.entrega;

public class EntregaBicicleta extends EntregaBase {

    public double getTaxaFixa() {
        return 2.0;
    }

    public double getValorPorKm() {
        return 0.5;
    }
}
