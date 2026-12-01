/**
 * Simula a consulta de disponibilidade do produto no serviço de estoque.
 */
public class ServicoEstoque {
    public static boolean isAvailable(Produto product) {
        System.out.println("Estoque disponível para: " + product.name);
        return true;
    }
}
