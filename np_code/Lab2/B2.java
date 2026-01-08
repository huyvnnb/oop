import java.util.Scanner;

public class B2 {
	public Integer substr(String s1, String s2){
		if(s1 == null || s2 == null){
			return null;
		}
		int n1 = s1.length(); int n2 = s2.length();
		if(n2 > n1){
			return null;
		}
		for(int i=0; i <= n1 - n2; i++){
			int j;
			for(j=0; j<n2; j++){
				if(s1.charAt(i + j) != s2.charAt(j)){
					break;
				}
			}
			if(j == n2){
				return i;
			}
		}
		return null;
	}
	
	public void concat(String s1, String s2){
		int n = s1.length();
		int m = s2.length();
		char[] s1Array = s1.toCharArray();
		char[] s2Array = s2.toCharArray();
		char[] result = new char[n+m];
		
		for(int i=0; i<n; i++){
			result[i] = s1.charAt(i);
		}
		for(int k=0; k<m; k++){
			result[n+k] = s2.charAt(k);
		}
		String newStr = new String(result);
		
		System.out.printf("Ket qua noi xau '%s' va '%s':\n", s1, s2);
		System.out.println("Xau moi: " + newStr);
		System.out.println("Tai vi tri: " + n);
	}
	
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("-------Tim xau-------");
		System.out.print("Nhap xau 1: "); String s1 = sc.nextLine();
		System.out.print("Nhap xau 2: "); String s2 = sc.nextLine();
		
		B2 b = new B2();
		Integer pos = b.substr(s1, s2);
		if(pos == null){
			System.out.printf("Khong tim thay xau '%s' trong '%s'\n", s2, s1);
		}
		else {
			System.out.printf("Tim thay xau '%s' trong xau '%s' tai vi tri %d\n", s2, s1, pos);
		}
		
		System.out.println("-------Noi hai xau-------");
		System.out.print("Nhap xau 1: "); String s3 = sc.nextLine();
		System.out.print("Nhap xau 2: "); String s4 = sc.nextLine();
		b.concat(s3, s4);
	}
}