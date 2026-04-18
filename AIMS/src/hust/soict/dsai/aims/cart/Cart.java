package hust.soict.dsai.aims.cart;
import hust.soict.dsai.aims.disc.DigitalVideoDisc;
public class Cart {
    public static final int MAX_NUMBERS_ORDERED = 20;
    private DigitalVideoDisc itemsOrdered[] = new DigitalVideoDisc[MAX_NUMBERS_ORDERED];
    private int qtyOrdered = 0;

    public void addDigitalVideoDisc(DigitalVideoDisc disc){
        //for(int i = 0;i < MAX_NUMBERS_ORDERED;i++){
        //    if(this.itemsOrdered[i] != null) cnt = cnt + 1;
        //}
        if(qtyOrdered >= 20){
            System.out.println("so luong order da day, khong them duoc");
            return;
        }
        itemsOrdered[this.qtyOrdered] = disc;
        this.qtyOrdered += 1;
    }
    public void addDigitalVideoDisc(DigitalVideoDisc[] list) { // 2.2
        for (int i = 0; i < list.length; i++) {
            if (qtyOrdered >= MAX_NUMBERS_ORDERED) {
                System.out.println("So luong da day, khong them duoc nua");
                return;
            }
            itemsOrdered[qtyOrdered] = list[i];
            qtyOrdered++;
            System.out.println("Da them mot dia vao hust.soict.dsai.aims.cart.Cart");
        }
    }
    public void addDigitalVideoDisc(DigitalVideoDisc dvd1, DigitalVideoDisc dvd2){ // 2.2
        addDigitalVideoDisc(new DigitalVideoDisc[] {dvd1, dvd2});
    }
    public void removeDigitalVideoDisc(DigitalVideoDisc disc){
        for(int i = 0;i < MAX_NUMBERS_ORDERED;i++) {
            if (this.itemsOrdered[i] == disc) {
                this.itemsOrdered[i] = null;
            }
            if(i + 1 < 20) {
                this.itemsOrdered[i] = this.itemsOrdered[i + 1];
            }
        }
        this.qtyOrdered -= 1;
    }

    public float totalCost(){
        float sum = 0f;
        for(int i = 0;i < qtyOrdered;i++){
           sum += this.itemsOrdered[i].getCost();
        }
        return sum;
    }
    public void inHang(){
        System.out.println("***********hust.soict.dsai.aims.cart.Cart**********");
        System.out.println("Ordered Items");
        for(int i = 0;i < qtyOrdered;i++){
            System.out.print(i+1 + "." + " ");
            System.out.print(this.itemsOrdered[i] + " " + "\n");
        }
        System.out.println("**************************");
    }
    public void searchDVD(int id){
        for(int i = 0; i < qtyOrdered;i++){
            if(itemsOrdered[i].getId() == id){
                System.out.println("Tim duoc");
                System.out.print(this.itemsOrdered[i] + "\n");
                return;
            }
        }
        System.out.println("Khong tim duoc");
    }
    public void searchDVD(String title){
        for(int i = 0;i < qtyOrdered;i++){
            if(itemsOrdered[i].isMatch(title)){
                System.out.println("Tim duoc");
                System.out.println(this.itemsOrdered[i] + "\n");
                return;
            }
        }
        System.out.println("khong tim duoc");
    }


}
