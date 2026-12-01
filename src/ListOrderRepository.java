import java.util.ArrayList;
import java.util.List;

/**
 * Repositorio alternativo: almacena los pedidos en una lista.
 * Demuestra que OrderService funciona con otra implementacion
 * sin modificar su logica de procesamiento.
 */
public class ListOrderRepository implements OrderRepository {
    private final List<Order> orders = new ArrayList<>();

    public void save(Order order) {
        orders.removeIf(o -> o.getId().equals(order.getId()));
        orders.add(order);
    }

    public Order find(String id) {
        for (Order order : orders) {
            if (order.getId().equals(id)) return order;
        }
        return null;
    }
}
