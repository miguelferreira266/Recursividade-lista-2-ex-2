package view;
import controller.DivisaoController;
import javax.swing.JOptionPane;
public class Principal
{
	public static void main (String args [])
	{
		 DivisaoController divisaoController = new DivisaoController();
		 int dividendo, divisor, resto;
		 do
		 {
			 dividendo = Integer.parseInt(JOptionPane.showInputDialog("Digite o dividendo inteiro"));
		 }while (dividendo <= 0);
		 do
		 {
			 divisor = Integer.parseInt(JOptionPane.showInputDialog("Digite o divisor inteiro"));
		 }while (divisor <= 0);
		 resto = divisaoController.divisao(dividendo, divisor);
		 System.out.println(resto);
	}
}