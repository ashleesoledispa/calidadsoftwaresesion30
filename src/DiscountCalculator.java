import java.util.HashMap;
import java.util.Map;

/**
 * OCP: el calculo ya no contiene una cadena if/else por tipo de cliente.
 * Cada tipo de cliente se asocia a una DiscountPolicy registrada.
 * Agregar un tipo nuevo = registrar una politica, sin tocar finalAmount().
 */
public class DiscountCalculator {
    private final Map<String, DiscountPolicy> policies = new HashMap<>();
    private final DiscountPolicy defaultPolicy = new NoDiscount();

    /** Configuracion estandar del sistema. */
    public DiscountCalculator() {
        register("REGULAR", new PercentageDiscount(5));
        register("PREMIUM", new PercentageDiscount(10));
        register("VIP", new PercentageDiscount(20));
    }

    public DiscountCalculator register(String customerType, DiscountPolicy policy) {
        policies.put(customerType, policy);
        return this;
    }

    public long finalAmount(Order order) {
        DiscountPolicy policy = policies.getOrDefault(order.getCustomerType(), defaultPolicy);
        return policy.apply(order.getTotalCents());
    }
}
