import java.util.Scanner;

public class Hello {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Xin moi nhap ten: ");
        String name = sc.nextLine();
		
		System.out.print("Nhap tuoi: ");
		byte age = sc.nextByte();
		
        System.out.println("Xin chao: " + name + ", ban " + age + " tuoi.");
    }
}
