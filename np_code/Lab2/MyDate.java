import java.util.Scanner;

public class MyDate {

	int date, month, year;
	public MyDate(){}
	
	public MyDate(MyDate d){
		this.date = d.date;
		this.month = d.month;
		this.year = d.year;
	}
	
	public void nhapTT(){
		Scanner sc = new Scanner(System.in);
		System.out.print("Nhap ngay: "); int date = sc.nextInt();
		System.out.print("Nhap thang: "); int month = sc.nextInt();
		System.out.print("Nhap nam: "); int year = sc.nextInt();
		this.date = date;
		this.month = month;
		this.year = year;
	}
	
	public void printDate(){
		System.out.printf("Ngay %d thang %d nam %d\n", this.date, this.month, this.year);
	}
	
	public static void main(String[] args){
		MyDate d = new MyDate();
		d.nhapTT();
		d.printDate();
	}
	
}