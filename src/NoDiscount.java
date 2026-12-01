/**
 * Politica por defecto: el total no cambia.
 */
public class NoDiscount implements DiscountPolicy {
    public long apply(long amountCents) { return amountCents; }
}
