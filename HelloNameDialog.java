import javax.swing.JOptionPane;

public class HelloNameDialog{
    public static void main(String[] args){
    String result;
    result = JOptionPane.showInputDialog("please text ur name: ");
    JOptionPane.showMessageDialog(null, "Hi " + result + "!");
    System.exit(0);
    }
}
