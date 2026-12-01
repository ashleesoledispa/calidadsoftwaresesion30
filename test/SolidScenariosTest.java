/**
 * Escenarios adicionales que verifican las funcionalidades y garantias
 * incorporadas durante la refactorizacion SOLID.
 * No sustituye a OrderManagementTest (las 8 pruebas originales).
 */
public class SolidScenariosTest {
    private static int passed;
    private static void check(String name, boolean condition) {
        if (!condition) throw new AssertionError(name);
        passed++;
        System.out.println("PASS: " + name);
    }

    public static void main(String[] args) {
        // OCP: descuento VIP del 20 %
        DiscountCalculator calculator = new DiscountCalculator();
        check("VIP discount 10000 -> 8000",
                calculator.finalAmount(new Order("V1", 10000, "VIP")) == 8000);

        // LSP: ambas modalidades cumplen el mismo contrato [0, amount]
        Payment[] payments = { new CreditCardPayment(), new DeferredPayment() };
        for (Payment p : payments) {
            long collected = p.pay(9500);
            check("Payment contract " + p.getClass().getSimpleName(),
                    collected >= 0 && collected <= 9500);
        }
        check("Immediate collects full amount", new CreditCardPayment().pay(9500) == 9500);
        check("Deferred collects nothing today", new DeferredPayment().pay(18000) == 0);

        System.out.println("Passed: " + passed);
    }
}
