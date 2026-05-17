import hust.soict.dsai.aims.cart.Cart;
import hust.soict.dsai.aims.media.Book;
import hust.soict.dsai.aims.media.CompactDisc;
import hust.soict.dsai.aims.media.DigitalVideoDisc;
import hust.soict.dsai.aims.media.Media;
import hust.soict.dsai.aims.store.Store;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static Store store = new Store();
    private static Cart cart = new Cart();

    public static void showMenu() {
        System.out.println("AIMS:");
        System.out.println("1. View store");
        System.out.println("2. Update store");
        System.out.println("3. See current cart");
        System.out.println("0. Exit");
        System.out.print("Choose: ");
    }

    public static void storeMenu() {
        System.out.println("1. See media details");
        System.out.println("2. Add to cart");
        System.out.println("3. Play media");
        System.out.println("4. See cart");
        System.out.println("0. Back");
        System.out.print("Choose: ");
    }

    public static void cartMenu() {
        System.out.println("1. Sort by Title");
        System.out.println("2. Sort by Cost");
        System.out.println("3. Remove media");
        System.out.println("4. Play media");
        System.out.println("5. Place order");
        System.out.println("0. Back");
        System.out.print("Choose: ");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            showMenu();
            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 0) break;

            switch (choice) {
                case 1:
                    handleStore(scanner);
                    break;
                case 2:
                    updateStore(scanner);
                    break;
                case 3:
                    handleCart(scanner);
                    break;
                default:
                    System.out.println("Invalid!");
            }
        }
        scanner.close();
    }

    // ===== STORE =====
    private static void handleStore(Scanner scanner) {
        while (true) {
            store.printStore();
            storeMenu();

            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 0) break;

            System.out.print("Enter title: ");
            String title = scanner.nextLine();
            Media media = store.search(title);

            if (media == null) {
                System.out.println("Not found!");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.println(media);
                    break;
                case 2:
                    cart.addMedia(media);
                    break;
                case 3:
                    playMedia(media);
                    break;
                case 4:
                    handleCart(scanner);
                    break;
            }
        }
    }

    // ===== UPDATE STORE =====
    private static void updateStore(Scanner scanner) {
        System.out.println("1. Add");
        System.out.println("2. Remove");
        int choice = scanner.nextInt();
        scanner.nextLine();

        if (choice == 1) {
            System.out.println("1.Book 2.CD 3.DVD");
            int type = scanner.nextInt();
            scanner.nextLine();

            System.out.print("ID: "); int id = scanner.nextInt(); scanner.nextLine();
            System.out.print("Title: "); String t = scanner.nextLine();
            System.out.print("Category: "); String c = scanner.nextLine();
            System.out.print("Cost: "); float cost = scanner.nextFloat(); scanner.nextLine();

            if (type == 1) {
                store.addMedia(new Book(id, t, c, cost));
            }
            else if (type == 2) {
                System.out.print("Director: "); String d = scanner.nextLine();
                System.out.print("Length: "); int len = scanner.nextInt(); scanner.nextLine();
                System.out.print("Artist: "); String art = scanner.nextLine();

                store.addMedia(new CompactDisc(id, t, c, d, cost, art, len));
            }
            else if (type == 3) {
                System.out.print("Director: "); String d = scanner.nextLine();
                System.out.print("Length: "); int len = scanner.nextInt(); scanner.nextLine();
                store.addMedia(new DigitalVideoDisc(id, t, c, d, cost, len));
            }
        }

        if (choice == 2) {
            System.out.print("Enter title: ");
            String title = scanner.nextLine();
            Media m = store.search(title);
            if (m != null) {
                store.removeMedia(m);
            } else {
                System.out.println("Not found!");
            }
        }
    }
    private static void handleCart(Scanner scanner) {
        while (true) {
            cart.printCart();
            cartMenu();

            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 0) break;

            switch (choice) {
                case 1:
                    cart.sortByTitle();
                    break;
                case 2:
                    cart.sortByCost();
                    break;
                case 3:
                    System.out.print("Enter title: ");
                    Media m = findInCart(scanner.nextLine());
                    if (m != null) cart.removeMedia(m);
                    else System.out.println("Not found!");
                    break;
                case 4:
                    System.out.print("Enter title: ");
                    Media p = findInCart(scanner.nextLine());
                    if (p != null) playMedia(p);
                    else System.out.println("Not found!");
                    break;
                case 5:
                    System.out.println("Order placed!");
                    cart = new Cart();
                    return;
            }
        }
    }
    private static Media findInCart(String title) {
        for (Media m : cart.getItemsOrdered()) {
            if (m.getTitle().equalsIgnoreCase(title)) return m;
        }
        return null;
    }

    private static void playMedia(Media m) {
        if (m instanceof DigitalVideoDisc) {
            ((DigitalVideoDisc) m).play();
        } else if (m instanceof CompactDisc) {
            ((CompactDisc) m).play();
        } else {
            System.out.println("Cannot play this media!");
        }
    }
}

/*
Question:
    1.What class should implement the Comparable interface?
=> Lớp cha trừu tượng Media nên hiện thực interface này (public abstract class Media implements Comparable<Media>).
    2. In those classes, how should you implement the compareTo()method be to reflect the ordering that we want?
=> em ghi đè phương thức compareTo() để định nghĩa quy tắc sắp xếp mặc định (Natural Ordering) cho mọi Class con cua Media.
 VD: @Override
public int compareTo(Media other) {
    // 1. So sánh tiêu chí Title trước (Alphabet tăng dần)
    int titleCompare = this.title.compareTo(other.getTitle());

    // Nếu Title khác nhau, trả về kết quả so sánh Title luôn
    if (titleCompare != 0) {
        return titleCompare;
    }

    // 2. Nếu trùng Title, so sánh Cost giảm dần
    // (Lấy giá của đối tượng 'other' so với đối tượng 'this')
    return Float.compare(other.getCost(), this.cost);
}
    3.Can we have two ordering rules of the item (by title then cost and by cost then title) if we use this Comparable interface approach?
=> Ta không thể có đồng thời cả hai quy tắc sắp xếp nếu chỉ sử dụng hướng tiếp cận Comparable. Vì overide method chỉ override 1 lần trong mỗii class con.
    4.Suppose the DVDs has a different ordering rule from the other media types, that is by title, then decreasing length, then cost. How would you modify your code to allow this?
=>    @Override
public int compareTo(Media other) {
    int titleCompare = this.getTitle().compareTo(other.getTitle());
    if (titleCompare != 0) {
        return titleCompare;
    }

    if (other instanceof Disc) {
        Disc otherDisc = (Disc) other;
        int lengthCompare = Integer.compare(otherDisc.getLength(), this.getLength());
        if (lengthCompare != 0) {
            return lengthCompare;
        }
    }
    return Float.compare(other.getCost(), this.getCost());
}
 */