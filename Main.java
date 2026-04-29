public class Main {
    public static void main(String[] args) {

        Cliente cliente = new Cliente("Bianca");

        FacturaService adapter = new FacturaAdapter();

        PedidoService pedido = new PedidoService(adapter);

        pedido.registrarPedido(cliente, 150.5);
    }
}