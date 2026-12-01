public class Ej4 {
    static int dividirCuota(int t, int m) {
        if (m <= 0) {
            throw new IllegalArgumentException("meses debe ser positivo");        
        }System.out.println(" dividiendo " + t + " en " + m);
        return t / m;
    }
    static int planPago(int t, int m) {
        System.out.println(" plan para " + m + " meses");
        int c = dividirCuota(t, m);
        System.out.println(" cuota calculada");
        return c;
    }
    public static void main(String[] x) {
        for (int m : new int[]{4, 0})try {
            System.out.println("Cuota: " + planPago(120, m));
        } catch (IllegalArgumentException e) {
            System.out.println("Plan rechazado: " + e.getMessage());
        }
    }
}
