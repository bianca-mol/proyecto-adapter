public class FacturaAdapter implements FacturaService {

    private LegacyBillingSystem legacy = new LegacyBillingSystem();

    @Override
    public void emitirFactura(Cliente cliente, double monto) {
        try {
            System.out.println("Generando factura...");

            legacy.generateBill(cliente.getNombre(), (float) monto);

            System.out.println("Factura OK: " + cliente.getNombre() + " - " + monto);

        } catch (Exception e) {
            System.out.println("Error al generar factura");
        }
    }
}