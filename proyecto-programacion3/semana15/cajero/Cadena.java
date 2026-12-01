import java.io.IOException;
public class Cadena {
 static double cargarTasa(String a)throws IOException{System.out.println(" cargarTasa("+a+")");if(!a.endsWith(".csv"))throw new IOException("Formato no soportado: "+a);return .05;}
 static double calcularInteres(int s,String a)throws IOException{System.out.println(" calcularInteres");return s*cargarTasa(a);}
 public static void main(String[]x){try{System.out.println("Interes: "+calcularInteres(1000,"tasas.csv"));System.out.println("Interes: "+calcularInteres(1000,"tasas.xls"));}catch(IOException e){System.out.println("main atrapa: "+e.getMessage());}}
}