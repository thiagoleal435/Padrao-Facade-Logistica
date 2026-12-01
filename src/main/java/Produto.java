/**
 * Representa o produto solicitado no pedido e compartilhado pelos serviços.
 */
public class Produto {
    public int productId;
    public String name;

    public Produto() {
    }

    public Produto(int idProduto, String name) {
        this.productId = idProduto;
        this.name = name;
    }
}
