import java.util.Scanner;

public class Sort {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        int[] a = new int[101];
        int n; // số phần tử
        System.out.println("Nhap so phan tu cua day: ");
        n = keyboard.nextInt();
        for (int i = 0; i < n; i++) {
            System.out.print("Nhap phan tu thu nhat: ");
            a[i] = keyboard.nextInt();
        }
        for (int i = 0; i < n; i++) {
            for(int j = i + 1;j < n;j++) {
                if(i + 1 >= n) System.exit(0);
                int tmp;
                if (a[i] > a[j]) {
                    tmp = a[i];
                    a[i] = a[j];
                    a[j] = tmp;
                }
            }
        }
        System.out.print("Day sau khi sort la: ");
        for (int i = 0; i < n; i++) {
            System.out.print(a[i] + " ");
        }
        System.exit(0);
    }
}
