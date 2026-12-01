public class PruebaLeer {

    public static void main(String[] x) {
        for (String t : new String[]{"50", " 25 ", "abc", "-10", "0"})try {
            System.out.println("\"" + t + "\" -> " + DepositoGUI.leerMonto(t));
        } catch (NumberFormatException e) {
            System.out.println("\"" + t + "\" -> NumberFormatException");
        } catch (IllegalArgumentException e) {
            System.out.println("\"" + t + "\" -> " + e.getMessage());
        }
    }
}
