public class Bai_2_2 {
	public static void main(String[] args){
		int count = 0;
		int start = 0;
		int total = 0;
		while(count <= 10){
			total += start;
			start += 2;
			count += 1;
		}
		System.out.println("Tong 10 so chan dau tien la: " + total);
	}
}