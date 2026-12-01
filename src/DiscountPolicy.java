/**
 * OCP: abstraccion de una politica de descuento.
 * Nuevas politicas se agregan creando nuevas implementaciones,
 * sin modificar la logica de calculo existente.
 */
public interface DiscountPolicy {
    long apply(long amountCents);
}
