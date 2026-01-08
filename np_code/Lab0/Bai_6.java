import java.util.Scanner;

public class Bai_6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap n: ");
        int n = sc.nextInt();
        
        float result = 0;
        for(int i=1; i<=n; i++){
            
            result += ((float)1/i);
        }
        
        System.out.println("Ket qua: " + result);
    }
}
