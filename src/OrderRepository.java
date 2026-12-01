/**
 * DIP: abstraccion de almacenamiento de la que depende OrderService.
 * Contrato: find() devuelve null cuando el pedido no existe.
 */
public interface OrderRepository {
    void save(Order order);
    Order find(String id);
}
