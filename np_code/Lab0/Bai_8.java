
import java.util.Scanner;

public class Bai_8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap n: ");
        int n = sc.nextInt();
        
        long currentFactorial = 1;
        double result = 0;
        
        for(int i=1; i<=n; i++){
            currentFactorial *= i;
            result += (double)i / currentFactorial;
        }
        
        System.out.println("Ket qua la: " + result);
    }
}
