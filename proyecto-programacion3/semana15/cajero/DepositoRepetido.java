import javax.swing.JOptionPane;
public class DepositoRepetido {public static void main(String[]x){Cuenta c=new Cuenta("Ana",100);
    boolean ok=false;while(!ok){String t=JOptionPane.showInputDialog("Monto a depositar:");
        if(t==null)return;try{c.depositar(DepositoGUI.leerMonto(t));
            ok=true;}catch(NumberFormatException e){JOptionPane.showMessageDialog(null,"Escriba solo numeros");
            }catch(IllegalArgumentException e){JOptionPane.showMessageDialog(null,e.getMessage());
             }}JOptionPane.showMessageDialog(null,"Saldo: $"+c.getSaldo());}}