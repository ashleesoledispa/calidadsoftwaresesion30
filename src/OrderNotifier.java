/**
 * SRP: unica responsabilidad -> avisar al cliente que su pedido fue confirmado.
 */
public class OrderNotifier {
    private final NotificationService notifications = new EmailNotification();

    public void notifyConfirmation(Order order) {
        notifications.sendEmail("Order confirmed: " + order.getId());
    }
}
