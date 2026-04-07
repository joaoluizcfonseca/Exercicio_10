import javax.swing.JOptionPane;
public class Principal {
    public static void main(String[] args) {
            int num1 , num2 ;
            double resultado;
            num1 = Integer.parseInt(JOptionPane.showInputDialog("Digite o primeiro numero:"));
            num2 = Integer.parseInt(JOptionPane.showInputDialog("Digite o segundo numero:"));
            resultado = num1 + num2;
            if (resultado >10){
                JOptionPane.showMessageDialog(null, "O resultado é maior que 10");
            }

    }
}