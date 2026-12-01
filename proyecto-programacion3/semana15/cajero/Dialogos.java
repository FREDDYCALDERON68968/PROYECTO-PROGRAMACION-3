import java.awt.Font;
import javax.swing.*;
public class Dialogos {
 static void confirmar(){int r=JOptionPane.showConfirmDialog(null,"Confirma el retiro de $50?","Confirmar",JOptionPane.YES_NO_OPTION);JOptionPane.showMessageDialog(null,r==JOptionPane.YES_OPTION?"Retiro realizado":"Operacion cancelada");}
 static void opciones(){String[]o={"Depositar","Retirar","Salir"};int i=JOptionPane.showOptionDialog(null,"Que desea hacer?","Cajero",JOptionPane.DEFAULT_OPTION,JOptionPane.QUESTION_MESSAGE,null,o,o[0]);if(i>=0)JOptionPane.showMessageDialog(null,"Eligio: "+o[i]);}
 static void lista(){String[]t={"Ahorro","Corriente","Plazo fijo"};Object v=JOptionPane.showInputDialog(null,"Tipo de cuenta:","Apertura",JOptionPane.QUESTION_MESSAGE,null,t,t[0]);if(v!=null)JOptionPane.showMessageDialog(null,"Cuenta de "+v);}
 static void formato(){JOptionPane.showMessageDialog(null,"<html><b>Comprobante</b><br>Titular: Ana<br>Saldo: <font color='green'>$150</font></html>");}
 static void fuenteEIcono(){UIManager.put("OptionPane.messageFont",new Font("SansSerif",Font.PLAIN,18));UIManager.put("OptionPane.buttonFont",new Font("SansSerif",Font.BOLD,16));ImageIcon logo=new ImageIcon("logo.png");JOptionPane.showMessageDialog(null,"Bienvenido a la cooperativa","Cooperativa",JOptionPane.PLAIN_MESSAGE,logo);}
 public static void main(String[]x){confirmar();opciones();lista();formato();fuenteEIcono();}
}