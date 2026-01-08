import java.util.Scanner;


public class B2 {
	public int UCLN(int a, int b){
		if(b == 0){
			return a;
		}
		return UCLN(b, a%b);
	}
	
	public long fibonacci(int n){
		long f0 = 0;
		long f1 = 1;
		if(n == 0){
			return f0;
		}
		else if(n == 1){
			return f1;
		}
		long fn = f0 + f1;
		for(int i=2; i<=n; i++){
			fn = f0 + f1;
			f0 = f1;
			f1 = fn;
		}
		return fn;
	}
	
	public static void main(String[] args){
		B2 b2 = new B2();
		Scanner sc = new Scanner(System.in);
		System.out.println("a) Tim uoc 2 so");
		System.out.print("Nhap so a: "); int a = sc.nextInt();
		System.out.print("Nhap so b: "); int b = sc.nextInt();
		System.out.printf("UCLN cua %d va %d la: %d\n", a, b, b2.UCLN(a, b));
		
		System.out.println("b) Tim so fibonacci thu n");
		System.out.print("Nhap n: "); int n = sc.nextInt();
		System.out.printf("F(%d) = %d\n", n, b2.fibonacci(n));
	}
}