/**
 * Centraliza as etapas do pedido e oculta do cliente a comunicação com os serviços.
 */
public class PedidoFacade {
    public static boolean processarPedido(Produto product) {
        System.out.println("Iniciando pedido: " + product.name);

        if (!ServicoEstoque.isAvailable(product)) {
            System.out.println("Pedido não processado: produto indisponível.");
            return false;
        }

        if (!ServicoPagamento.makePayment()) {
            System.out.println("Pedido não processado: pagamento recusado.");
            return false;
        }

        ServicoRemessa.shipProduct(product);
        System.out.println("Pedido processado com sucesso.");
        return true;
    }
}
