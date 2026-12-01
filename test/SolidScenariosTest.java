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

        System.out.println("Passed: " + passed);
    }
}
