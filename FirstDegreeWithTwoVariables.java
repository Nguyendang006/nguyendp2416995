import javax.swing.JOptionPane;

public class FirstDegreeWithTwoVariables {
    public static void main (String[] args){
	String strNum1, strNum2 , strNum3, strNum4;

	String strT1, strT2;

	strNum1 = JOptionPane.showInputDialog(null,
					      "Please input a1( a1x + b1 = c): ",
					      JOptionPane.INFORMATION_MESSAGE);
	double a1 = Double.parseDouble(strNum1);
	strNum2 = JOptionPane.showInputDialog(null,
					      "Please input b1( a1x + b1 = c):",
					      JOptionPane.INFORMATION_MESSAGE);
	double b1 = Double.parseDouble(strNum2);
	strNum3 = JOptionPane.showInputDialog(null,
					      "Please input a2( a2x + b2 = c1):",
					      JOptionPane.INFORMATION_MESSAGE);
	double a2 = Double.parseDouble(strNum3);
	strNum4 = JOptionPane.showInputDialog(null,
					      "Please input b2( a2x + b2 = c1):",
					      JOptionPane.INFORMATION_MESSAGE);
 	double b2 = Double.parseDouble(strNum4);

	strT1 = JOptionPane.showInputDialog(null,
					      "Please input c1( a1x + b1 = c1):",
					      JOptionPane.INFORMATION_MESSAGE);
	double c1 = Double.parseDouble(strT1);
	strT2 = JOptionPane.showInputDialog(null,
					      "Please input c2( a2x + b2 = c1):",
					      JOptionPane.INFORMATION_MESSAGE);
        double c2 = Double.parseDouble(strT2);


	double dinh_thuc = (a1 * b2 - a2 * b1);

	if(dinh_thuc == 0){
	    System.out.println("he vo nghiem\n");
	    System.exit(1);
	}

	double dinh_thuc1 = (a1 * c2 - a2 * c1);

	double dinh_thuc2 = (b1 * c2 - b2 * c1);

	System.out.println("nghiem x1 cua pt la" + dinh_thuc1/dinh_thuc + "\n");
	System.out.println("nghiem x2 cua pt la" + dinh_thuc2/dinh_thuc + "\n");

	System.exit(0);
    }
}

	

