/**
 * SRP: unica responsabilidad -> avisar al cliente que su pedido fue confirmado.
 * ISP: depende solo de EmailSender, la capacidad que realmente necesita.
 */
public class OrderNotifier {
    private final EmailSender email;

    public OrderNotifier(EmailSender email) {
        this.email = email;
    }

    public void notifyConfirmation(Order order) {
        email.sendEmail("Order confirmed: " + order.getId());
    }
}
