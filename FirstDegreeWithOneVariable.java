import javax.swing.JOptionPane;

public class FirstDegreeWithOneVariable {
    public static void main(String[] args){
	String strNum1, strNum2;

	strNum1 = JOptionPane.showInputDialog(null,
					      "Please input a (ax+b):",
					      JOptionPane.INFORMATION_MESSAGE);
	double a = Double.parseDouble(strNum1);

	strNum2 = JOptionPane.showInputDialog(null,
					      "Please input b (ax+b)",
					      JOptionPane.INFORMATION_MESSAGE);
	double b = Double.parseDouble(strNum2);

	if(a == 0){
	    System.out.println("phuong trinh vo nghiem\n");
	    System.exit(1);
	}

	System.out.println("nghiem cua phuong trinh la" + -b/a + "\n");
	System.exit(0);
    }
}
