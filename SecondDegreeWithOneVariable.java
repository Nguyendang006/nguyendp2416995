import javax.swing.JOptionPane;

public class SecondDegreeWithOneVariable {
    public static void main(String[] args) {
	String strNum1, strNum2, strNum3;

	strNum1 = JOptionPane.showInputDialog(null,
					      "Please input a (ax^2+bx+c):",
					      JOptionPane.INFORMATION_MESSAGE);
	double a = Double.parseDouble(strNum1);

	strNum2 = JOptionPane.showInputDialog(null,
					      "Please input b (ax^2+bx+c)",
					      JOptionPane.INFORMATION_MESSAGE);
	double b = Double.parseDouble(strNum2);

	strNum3 = JOptionPane.showInputDialog(null,
					      "Please input c (ax^2+bx+c)",
					      JOptionPane.INFORMATION_MESSAGE);

	double c = Double.parseDouble(strNum3);

	if(a == 0 && b == 0 && c != 0) {
	    System.out.println("phuong trinh vo nghiem" + "\n");
	    System.exit(0);
	}
	else if(a == 0 && b == 0 && c == 0) {
	    System.out.println("phuong trinh co vo so nghiem" + "\n");
	}
	else if(a == 0) {
	    System.out.println("phuong trinh co nghiem duy nhat " + -(c/b) + "\n");
	}
	else {
	    double delta = b * b - 4 * a * c;
	    if(delta < 0) {
		System.out.println("phuong trinh vo nghiem");
	    }
	    else if(delta == 0) {
		System.out.println("phuong trinh co nghiem duy nhat: " + -b/(2*a) + "\n");
	    }
	    else {
		System.out.println("phuong trinh co 2 nghiem phan biet" + "\n");
	    }
	}
	System.exit(0);
    }
}
