import java.util.Scanner;

public class Bai_1_3 {
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.print("Nhap so thu nhat: ");
		double a = sc.nextDouble();
		System.out.print("Nhap so thu hai: ");
		double b = sc.nextDouble();
		
		System.out.println("Tong: " + (a + b));
        System.out.println("Hieu: " + (a - b));
        System.out.println("Tich: " + (a * b));
        if (b != 0)
            System.out.println("Thuong: " + (a / b));
        else
            System.out.println("Khong the chia cho 0");
		
		
	}
	
}