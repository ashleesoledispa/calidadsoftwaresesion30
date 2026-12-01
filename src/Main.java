/**
 * Punto de composicion: aqui se eligen las implementaciones concretas
 * y se inyectan en OrderService (DIP).
 */
public class Main {
    public static void main(String[] args) {
        OrderService service = new OrderService(
                new MemoryOrderRepository(),
                new DiscountCalculator(),
                new InvoiceGenerator(),
                new OrderNotifier(new EmailNotification()));
        service.processOrder(new Order("A01", 10000, "REGULAR"), new CreditCardPayment());
        service.processOrder(new Order("A02", 20000, "PREMIUM"), new DeferredPayment());
    }
}
