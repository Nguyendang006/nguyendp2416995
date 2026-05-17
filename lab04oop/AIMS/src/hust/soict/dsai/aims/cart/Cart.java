package hust.soict.dsai.aims.cart;

import hust.soict.dsai.aims.media.Media;
import java.util.ArrayList;
import java.util.Collections;

public class Cart {
    public static final int MAX_NUMBERS_ORDERED = 20;
    private ArrayList<Media> itemsOrdered = new ArrayList<Media>();

    public void addMedia(Media num_1){
        itemsOrdered.add(num_1);
        System.out.println("Add successfully! ");
    }

    public void removeMedia(Media num_1){
        itemsOrdered.remove(num_1);
        System.out.println("Remove successfully!");
    }

    public float totalCost(){
        float sum = 0f;
        for(Media media : itemsOrdered){
            sum += media.getCost();
        }
        return sum;
    }
    public void printCart() {
        System.out.println("*************** CART ***************");

        if (itemsOrdered.isEmpty()) {
            System.out.println("Cart is empty");
        } else {
            int i = 1;
            for (Media media : itemsOrdered) {
                System.out.println(i + ". " + media);
                i++;
            }
            System.out.println("-----------------------------------");
            System.out.println("Total cost: " + totalCost() + " $");
        }

        System.out.println("***********************************");
    }
    public ArrayList<Media> getItemsOrdered() {
        return itemsOrdered;
    }

    public void sortByTitle() {
        Collections.sort(itemsOrdered, Media.COMPARE_BY_TITLE_COST);
        System.out.println("Cart sorted by Title!");
    }
    public void sortByCost() {
        Collections.sort(itemsOrdered, Media.COMPARE_BY_COST_TITLE);
        System.out.println("Cart sorted by Cost!");
    }
}
