import hust.soict.dsai.aims.cart.Cart;
import hust.soict.dsai.aims.disc.DigitalVideoDisc;

public static void main(String[] args){
    Cart anOrder = new Cart();
    DigitalVideoDisc dvd1 = new DigitalVideoDisc("The Lion King","Animation","Roger ALlers",87,19.15f);
    anOrder.addDigitalVideoDisc(dvd1);

    DigitalVideoDisc dvd2 = new DigitalVideoDisc("Star wars","Science ","Ge0gre Lucas",87,24.15f);
    anOrder.addDigitalVideoDisc(dvd2);

    DigitalVideoDisc dvd3 = new DigitalVideoDisc("The Lion King1","Animation1","Dang Phuc Nguyen",87,19.15f);
    anOrder.addDigitalVideoDisc(dvd3);

    System.out.println("Total cost is: ");
    System.out.println(anOrder.totalCost());
    anOrder.removeDigitalVideoDisc(dvd1);
    anOrder.inHang();

}