/**
 * Escenarios adicionales que verifican las funcionalidades y garantias
 * incorporadas durante la refactorizacion SOLID.
 * No sustituye a OrderManagementTest (las 8 pruebas originales).
 */
public class SolidScenariosTest {
    private static int passed;
    private static void check(String name, boolean condition) {
        if (!condition) throw new AssertionError(name);
        passed++;
        System.out.println("PASS: " + name);
    }

    public static void main(String[] args) {
        // OCP: descuento VIP del 20 %
        DiscountCalculator calculator = new DiscountCalculator();
        check("VIP discount 10000 -> 8000",
                calculator.finalAmount(new Order("V1", 10000, "VIP")) == 8000);

        // LSP: ambas modalidades cumplen el mismo contrato [0, amount]
        Payment[] payments = { new CreditCardPayment(), new DeferredPayment() };
        for (Payment p : payments) {
            long collected = p.pay(9500);
            check("Payment contract " + p.getClass().getSimpleName(),
                    collected >= 0 && collected <= 9500);
        }
        check("Immediate collects full amount", new CreditCardPayment().pay(9500) == 9500);
        check("Deferred collects nothing today", new DeferredPayment().pay(18000) == 0);

        // SRP: factura con el mismo formato original
        InvoiceGenerator invoices = new InvoiceGenerator();
        check("Invoice format", invoices.generate(new Order("A01", 10000, "REGULAR"), 9500, 9500)
                .equals("INVOICE A01 | total cents=9500 | collected cents=9500"));

        // ISP: el notificador solo necesita EmailSender; se sustituye por un doble de prueba
        StringBuilder sent = new StringBuilder();
        EmailSender fakeEmail = message -> sent.append(message);
        new OrderNotifier(fakeEmail).notifyConfirmation(new Order("A02", 20000, "PREMIUM"));
        check("Email confirmation message", sent.toString().equals("Order confirmed: A02"));

        // DIP: la misma logica de OrderService funciona con ambos repositorios
        OrderRepository[] repositories = { new MemoryOrderRepository(), new ListOrderRepository() };
        for (OrderRepository repository : repositories) {
            String name = repository.getClass().getSimpleName();
            OrderService service = new OrderService(repository, new DiscountCalculator(),
                    new InvoiceGenerator(), new OrderNotifier(new EmailNotification()));
            Order regular = new Order("R1", 10000, "REGULAR");
            Order premium = new Order("R2", 20000, "PREMIUM");
            Order vip = new Order("R3", 10000, "VIP");
            check(name + ": immediate payment", service.processOrder(regular, new CreditCardPayment()) == 9500);
            check(name + ": deferred payment", service.processOrder(premium, new DeferredPayment()) == 0);
            check(name + ": VIP immediate payment", service.processOrder(vip, new CreditCardPayment()) == 8000);
            check(name + ": stored regular order", service.findOrder("R1") == regular);
            check(name + ": stored deferred order", service.findOrder("R2") == premium);
            check(name + ": unknown order is null", service.findOrder("missing") == null);
            // OCP: un tipo de cliente sin politica registrada no recibe descuento
            Order other = new Order("R4", 10000, "OTHER");
            check(name + ": unknown customer type, no discount",
                    service.processOrder(other, new CreditCardPayment()) == 10000);
            check(name + ": stored unknown-type order", service.findOrder("R4") == other);
        }

        System.out.println("Passed: " + passed);
    }
}
