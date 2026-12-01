/**
 * Simula o envio do produto ao cliente pelo serviço de logística.
 */
public class ServicoRemessa {
    public static void shipProduct(Produto product) {
        System.out.println("Produto enviado ao cliente: " + product.name);
    }
}
