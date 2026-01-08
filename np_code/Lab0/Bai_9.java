
import java.util.Scanner;


public class Bai_9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap n: ");
        int n = sc.nextInt();
        long f0 = 1;
        long f1 = 1;
        long fn = 1;
        if (n == 0 || n == 1) {
            fn = 1;
        } else {
            for (int i = 2; i <= n; i++) {
                fn = f0 + f1;
                f0 = f1;
                f1 = fn;
            }
        }
        System.out.println("So fibonaci thu " + n + " la: " + fn);
    }
}
