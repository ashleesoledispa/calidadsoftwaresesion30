/**
 * Politica de descuento por porcentaje (calculo en centavos enteros).
 */
public class PercentageDiscount implements DiscountPolicy {
    private final int percentage;

    public PercentageDiscount(int percentage) {
        if (percentage < 0 || percentage > 100)
            throw new IllegalArgumentException("Invalid percentage");
        this.percentage = percentage;
    }

    public long apply(long amountCents) {
        return amountCents - amountCents * percentage / 100;
    }
}
