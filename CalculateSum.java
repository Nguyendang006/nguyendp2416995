import javax.swing.JOptionPane;

public class CalculateSum {
    public static void main(String[] args){
    String strNum1, strNum2;
    strNum1 = JOptionPane.showInputDialog(null,
					  "Please input the first number:", JOptionPane.INFORMATION_MESSAGE);
    double num1 = Double.parseDouble(strNum1);

    strNum2 = JOptionPane.showInputDialog(null,
					  "Please input the second number:",JOptionPane.INFORMATION_MESSAGE);
    double num2 = Double.parseDouble(strNum2);

    double sum = num1 + num2;

    System.out.println("tong cua ban la: " + sum + "\n");

    if(num1 == 0 || num2 == 0) {
	System.out.println("ban qua kem \n");
	System.exit(1);
    }

    System.out.println("phep chia cua ban la:" + num1/num2 + "\n");

    double product = num1 * num2;

    System.out.println("phep nhan cua ban la:" + product + "\n");

    double difference = num1 - num2;

    System.out.println("phep tru cua ban la" + difference + "\n");

    System.exit(0);
    }
}
