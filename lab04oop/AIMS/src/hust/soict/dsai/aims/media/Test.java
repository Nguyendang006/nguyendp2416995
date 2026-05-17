package hust.soict.dsai.aims.media;

import hust.soict.dsai.aims.media.*;
import java.util.ArrayList;

public class Test {
    public static void main(String[] args) {

        ArrayList<Media> mediae = new ArrayList<Media>();

        Media dvd = new DigitalVideoDisc(1, "Inception", "Sci-Fi", "Christopher Nolan", 150000.0f, 148);
        Media cd = new CompactDisc(2, "Nhạc Trịnh", "Âm nhạc", "Dang Phuc Nguyen", 120000.0f, "Khánh Ly",60);
        Media book = new Book(3, "Giáo trình OOP", "Giáo dục", 85000.0f);

        mediae.add(dvd);
        mediae.add(cd);
        mediae.add(book);

        for(Media m: mediae) {
            System.out.println(m.toString());
        }
        }
}