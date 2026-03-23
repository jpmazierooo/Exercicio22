
import javax.swing.JOptionPane;
public class Main {

    public static void main(String[] args) {
        double i = 1;
        double soma = 0;
        while (i <= 1000) {
            soma = soma + i;
            i++;
        }
        double media = soma / 1000;
        JOptionPane.showMessageDialog(null, "A média é: " + media);

    }
}
