package hust.soict.dsai.aims.store;

import hust.soict.dsai.aims.disc.DigitalVideoDisc;

public class Store {
    private DigitalVideoDisc[] itemsInStore = new DigitalVideoDisc[100000];

    public void addDVD(DigitalVideoDisc dvd) {
        for (int i = 0; i < itemsInStore.length; i++)
            if (itemsInStore[i] == null) {
                itemsInStore[i] = dvd;
                break;
            }
    }

    public void removeDVD(DigitalVideoDisc dvd) {
        for (int i = 0; i < itemsInStore.length; i++) {
            if (itemsInStore[i] == dvd) {
                itemsInStore[i] = null;
                for (int j = i; j < itemsInStore.length; j++) {
                    itemsInStore[j] = itemsInStore[j + 1];
                }
            }
        }
    }

    public void printDVD() {
        for (int i = 0; i < 100000; i++) {
            if (itemsInStore[i] != null) {
                System.out.println(this.itemsInStore[i]);
            }
        }
    }
}