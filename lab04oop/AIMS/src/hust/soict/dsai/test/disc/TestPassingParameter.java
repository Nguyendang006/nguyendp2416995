/*   package hust.soict.dsai.test.disc;

import hust.soict.dsai.aims.media.DigitalVideoDisc;

public class TestPassingParameter {
    public static void main(String[] args){
        DigitalVideoDisc jungleDVD = new DigitalVideoDisc("Jungle");
        DigitalVideoDisc cinderellaDVD = new DigitalVideoDisc("Cinderella");

        swap(jungleDVD, cinderellaDVD);
        System.out.println("Jungle dvd title: " + jungleDVD.getTitle());
        System.out.println("Cinderella dvd title: " + cinderellaDVD.getTitle());

        changeTitle(jungleDVD, cinderellaDVD.getTitle());
        System.out.println("jungle dvd title: " + jungleDVD.getTitle());

    }

    public static void swap(DigitalVideoDisc o1, DigitalVideoDisc o2){
        DigitalVideoDisc tmp = o1;
        o1 = o2;
        o2 = tmp; // chi co getter setter thoi a
    }
    public static void swap1(DigitalVideoDisc o1, DigitalVideoDisc o2){
        DigitalVideoDisc tmp = new DigitalVideoDisc(o1.getTitle());
        o1.setTitle(o2.getTitle());
        o2.setTitle(tmp.getTitle());
    }

    public static void changeTitle(DigitalVideoDisc dvd, String title){
        String oldTitle = dvd.getTitle();
        dvd.setTitle(title);
        dvd = new DigitalVideoDisc(oldTitle);
    }

    /*
    Trả lời 2 câu hỏi ở Mục 3. Passing parameter
    +)Bởi vì khi đó o1 sẽ lưu bản sao địa chỉ của object jungleDVD và o2 sẽ lưu bản sao địa chỉ của object Cinderellla và sự thay đổi đấy không liên quan đến bên ngoài.
    +)Vì lệnh setter getter sẽ thay đổi thông tin của object
     */
