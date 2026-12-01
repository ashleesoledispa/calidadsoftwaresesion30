/**
 * SRP: OrderService solo coordina el flujo del pedido; la facturacion
 *      y la notificacion se delegan a clases especializadas.
 * DIP: depende de la abstraccion OrderRepository y recibe todas sus
 *      dependencias desde el exterior (inyeccion por constructor).
 */
public class OrderService {
    private final OrderRepository repository;
    private final DiscountCalculator discounts;
    private final InvoiceGenerator invoices;
    private final OrderNotifier notifier;

    public OrderService(OrderRepository repository, DiscountCalculator discounts,
                        InvoiceGenerator invoices, OrderNotifier notifier) {
        this.repository = repository;
        this.discounts = discounts;
        this.invoices = invoices;
        this.notifier = notifier;
    }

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
