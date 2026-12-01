/**
 * Demonstra como o cliente processa um pedido usando somente a Facade.
 */
public class Main {
    public static void main(String[] args) {
        Produto produto = new Produto(1, "Teclado");
        PedidoFacade.processarPedido(produto);
    }
}
