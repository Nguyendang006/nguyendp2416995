import java.util.Scanner;

public class Bai64 {
    public static boolean KiemTraNamNhuan(int year) {
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
    }

    public static int Thang(String month) {
        month = month.toLowerCase();

        switch (month) {
            case "1": case "jan": case "january": case "jan.":
                return 1;
            case "2": case "feb": case "february": case "feb.":
                return 2;
            case "3": case "mar": case "march": case "mar.":
                return 3;
            case "4": case "apr": case "april": case "apr.":
                return 4;
            case "5": case "may":
                return 5;
            case "6": case "jun": case "june": case "jun.":
                return 6;
            case "7": case "jul": case "july": case "jul.":
                return 7;
            case "8": case "aug": case "august": case "aug.":
                return 8;
            case "9": case "sep": case "september": case "sep.":
                return 9;
            case "10": case "oct": case "october": case "oct.":
                return 10;
            case "11": case "nov": case "november": case "nov.":
                return 11;
            case "12": case "dec": case "december": case "dec.":
                return 12;
            default: return -1;
        }
    }
    public static int Ngay(int month, int year ) {
        switch (month) {
            case 1: case 3: case 5: case 7: case 8: case 10: case 12:
                return 31;
            case 2:
                if (KiemTraNamNhuan(year)) return 29;
                return 28;
            case 4: case 6: case 9: case 11:
                return 30;
            default: return 0;
        }
    }
    public static void main(String[] args){
            Scanner keyboard = new Scanner(System.in);
        int tmp;
        while (true) {
                System.out.print("Ban nhap thang: ");
                String month = keyboard.nextLine();
                tmp = Thang(month);
                if (tmp != -1) break;
                else System.out.print("Ban nhap sai roi. Kem qua!\n");
        }

        String year;
        while (true) {
            System.out.print("Gio ban nhap nam giup minh: ");
            year = keyboard.nextLine();
            int cnt = 0;
            for (int i = 0; i < year.length(); i++) {
                if (Character.isDigit(year.charAt(i))) cnt++;
            }
            if (cnt != 4) {
                System.out.print("Ban nhap lai nam giup minh!\n");
                continue;
            } else break;
        }
        int year1 = Integer.parseInt(year);
        int day = Ngay(tmp,year1);
        System.out.print("So ngay cua thang/nam la: " + day);
        System.exit(0);
    }
}