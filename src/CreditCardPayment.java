/** Pago inmediato: cobra hoy el importe completo. */
public class CreditCardPayment implements Payment {
    public long pay(long amountCents) { return amountCents; }
}
