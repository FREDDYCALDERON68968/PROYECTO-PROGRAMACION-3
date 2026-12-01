public class Inscripcion {
    static void validarEdad(int e) {
        if (e < 16 || e > 80) {
            throw new IllegalArgumentException("Edad fuera de rango: " + e);
        }}
    public static void main(String[] x) {
        int n = 0;
        for (int e : new int[]{25, 12, 40, 95})try {
            validarEdad(e);
            n++;
            System.out.println(e + ": inscrito");
        } catch (IllegalArgumentException ex) {
            System.out.println(e + ": " + ex.getMessage());
        }
        System.out.println("Aceptados: " + n);
    }
}
