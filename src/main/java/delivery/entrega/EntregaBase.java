package delivery.entrega;

import delivery.Configuracao;

public abstract class EntregaBase implements Entrega {

    public double calcular(double distancia) {
        if (distancia < 0) {
            throw new IllegalArgumentException("Distância inválida");
        }
        double valor = this.getTaxaFixa() + (distancia * this.getValorPorKm());
        return valor * (1 + Configuracao.getInstance().getTaxaServico());
    }

    public abstract double getTaxaFixa();

    public abstract double getValorPorKm();
}
