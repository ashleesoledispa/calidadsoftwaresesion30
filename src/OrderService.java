/**
 * SRP: OrderService solo coordina el flujo del pedido.
 * La facturacion y la notificacion se delegan a clases especializadas.
 */
public class OrderService {
    private final MemoryOrderRepository repository = new MemoryOrderRepository();
    private final DiscountCalculator discounts = new DiscountCalculator();
    private final InvoiceGenerator invoices = new InvoiceGenerator();
    private final OrderNotifier notifier = new OrderNotifier();

    public long processOrder(Order order, Payment payment) {
        long amount = discounts.finalAmount(order);
        // LSP: sin instanceof; toda modalidad se trata igual a traves del contrato.
        long collected = payment.pay(amount);
        if (collected < 0 || collected > amount)
            throw new IllegalStateException("Payment contract violated");
        repository.save(order);
        System.out.println(invoices.generate(order, amount, collected));
        notifier.notifyConfirmation(order);
        return collected;
    }

    public Order findOrder(String id) { return repository.find(id); }
}
