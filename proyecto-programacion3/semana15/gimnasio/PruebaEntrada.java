public class PruebaEntrada {
    public static void main(String[] x) {
        for (String t : new String[]{"18", "edad", "150", " 65 "})try {
            System.out.println("\"" + t + "\" -> " + Entrada.validarEntero(t, 16, 80));
        } catch (NumberFormatException e) {
            System.out.println("\"" + t + "\" -> no es numero");
        } catch (IllegalArgumentException e) {
            System.out.println("\"" + t + "\" -> " + e.getMessage());
        }
    }
}
