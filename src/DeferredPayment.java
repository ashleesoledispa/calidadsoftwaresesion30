/** Pago diferido: regla de negocio vigente, hoy no se cobra nada. */
public class DeferredPayment implements Payment {
    public long pay(long amountCents) { return 0; }
}
