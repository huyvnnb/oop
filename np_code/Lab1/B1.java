import java.util.Scanner;

public class B1 {
	public static void main(String[] args){
 		Scanner sc = new Scanner(System.in);
		System.out.print("Nhap ten cua ban: ");
		String hoTen = sc.nextLine();
		
		System.out.print("Nhap ma sinh vien: "); String maSV = sc.nextLine();
		System.out.print("Nhap lop: "); String lop = sc.nextLine();
		System.out.print("Nhap dia chi email: "); String email = sc.nextLine();
		
		System.out.print(hoTen + "\t" + maSV + "\t" + lop + "\t" + email + "\n");
				
		for (int i=9; i>=0; i--){
			if(i > 1){
				System.out.printf("%d bottles of beer on the wall, %d bottles of beer.\n", i, i);
				System.out.println("Take one down, pass it around,");
			} else if(i == 1){
				System.out.printf("%d bottle of beer on the wall, %d bottle of beer.\n", i, i);
				System.out.println("Take one down, pass it around,");
			}
			else {
				System.out.println("No more bottles of beer on the wall.");
			}
		}
	}
}