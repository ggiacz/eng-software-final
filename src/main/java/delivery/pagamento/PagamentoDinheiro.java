package delivery.pagamento;

public class PagamentoDinheiro implements Pagamento {

    @Override
    public double calcular(double valor) {
        return valor;
    }
}
