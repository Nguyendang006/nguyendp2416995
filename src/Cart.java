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
    public void removeDigitalVideoDisc(DigitalVideoDisc disc){
        for(int i = 0;i < MAX_NUMBERS_ORDERED;i++){
            if(this.itemsOrdered[i] == disc) {
                this.itemsOrdered[i] = null;
                this.itemsOrdered[i] = this.itemsOrdered[i+1];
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
        for(int i = 0;i < qtyOrdered;i++){
            System.out.print(this.itemsOrdered[i] + " " + "\n");
        }
    }


}
