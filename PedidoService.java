public class PedidoService {

    private FacturaService factura;

    public PedidoService(FacturaService factura) {
        this.factura = factura;
    }

    public void registrarPedido(Cliente cliente, double monto) {

        if (cliente != null && monto > 0) {
            System.out.println("Pedido registrado");

            // AQUÍ se usa el Adapter
            factura.emitirFactura(cliente, monto);

        } else {
            System.out.println("Pedido inválido");
        }
    }
}