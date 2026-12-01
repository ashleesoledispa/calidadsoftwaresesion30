/**
 * LSP: contrato comun para todas las modalidades de pago.
 *
 * Contrato: para un importe positivo, devuelve el importe cobrado
 * inmediatamente, en centavos, dentro del rango [0, amountCents].
 *  - Pago inmediato: cobra el importe completo.
 *  - Pago diferido:  no cobra nada hoy (0); el saldo queda pendiente.
 *
 * Cualquier implementacion puede sustituir a otra sin que el cliente
 * (OrderService) necesite conocer el tipo concreto.
 */
public interface Payment {
    long pay(long amountCents);
}
