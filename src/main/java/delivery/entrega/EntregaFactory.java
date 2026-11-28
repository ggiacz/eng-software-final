package delivery.entrega;

public class EntregaFactory {

    public static Entrega obterEntrega(String tipo) {
        Object objeto = null;
        try {
            Class<?> classe = Class.forName("delivery.entrega.Entrega" + tipo);
            objeto = classe.getDeclaredConstructor().newInstance();
        } catch (Exception ex) {
            throw new IllegalArgumentException("Entrega inexistente");
        }
        if (!(objeto instanceof Entrega)) {
            throw new IllegalArgumentException("Entrega inválida");
        }
        return (Entrega) objeto;
    }
}
