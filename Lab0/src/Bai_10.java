
import java.util.Scanner;


public class Bai_10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap n: ");
        long n = sc.nextLong();
        long tmp = n;
        
        
        int result = 0;
        while(tmp > 0) {
            result += (tmp % 10);
            tmp /= 10;
        }
        
        System.out.println("Tong cac so cua " + n + " la: " + result);
    }
}
