import java.util.Scanner;

public class PS {
	int tuSo, mauSo;
	public PS(int tuSo, int mauSo){
		if(mauSo < 0){
			tuSo = -tuSo;
			mauSo = -mauSo;
		}
		this.tuSo = tuSo;
		this.mauSo = mauSo;
	}
	
	public PS(String ts, String ms){
		int tuSo = Integer.parseInt(ts);
		int mauSo = Integer.parseInt(ms);
		if(mauSo < 0){
			tuSo = -tuSo;
			mauSo = -mauSo;
		}
		this.tuSo = tuSo;
		this.mauSo = mauSo;
	}
	
	public PS add(PS ps){
		int msChung = lcm(this.mauSo, ps.mauSo);
		int tuSo1 = (msChung / this.mauSo) * this.tuSo;
		int tuSo2 = (msChung / ps.mauSo) * ps.tuSo;
		int tong = tuSo1 + tuSo2;
		return new PS(tong, msChung);
	}
	
	public PS sub(PS ps){
		int msChung = lcm(this.mauSo, ps.mauSo);
		int tuSo1 = (msChung / this.mauSo) * this.tuSo;
		int tuSo2 = (msChung / ps.mauSo) * ps.tuSo;
		int hieu = tuSo1 - tuSo2;
		return new PS(hieu, msChung);
	}
	
	public PS mul(PS ps){
		int tuSo = this.tuSo * ps.tuSo;
		int mauSo = this.mauSo * ps.mauSo;
		int ucln = gcd(tuSo, mauSo);
		
		int tuSoMoi = tuSo / ucln;
		int mauSoMoi = mauSo / ucln;
		return new PS(tuSoMoi, mauSoMoi);
	}
	
	public PS div(PS ps){
		int tuSo = this.tuSo * ps.mauSo;
		int mauSo = this.mauSo * ps.tuSo;
		
		int ucln = gcd(tuSo, mauSo);
		
		int tuSoMoi = tuSo / ucln;
		int mauSoMoi = mauSo / ucln;
		return new PS(tuSoMoi, mauSoMoi);
		
	}
	
	public String toString(){
		return this.tuSo + "/" + this.mauSo;
	}
	
	public PS rutGon(){
		int ts = Math.abs(this.tuSo);
		int ms = Math.abs(this.mauSo);
		int ucln = gcd(ts, ms);
		int tsm = this.tuSo / ucln;
		int msm = this.mauSo / ucln;
		return new PS(tsm, msm);
	}
	
	static int gcd(int a, int b){
		if(b == 0){
			return a;
		}
		return gcd(b, a%b);
	}
	
	static int lcm(int a, int b){
		return a * b / gcd(a, b);
	}
	
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Nhap phan so 1: "); 
		System.out.print("Nhap tu so: "); int ts1 = sc.nextInt();
		System.out.print("Nhap mau so: "); int ms1 = sc.nextInt();
		
		PS ps1 = new PS(ts1, ms1);
		
		System.out.println("Nhap phan so 2: "); 
		System.out.print("Nhap tu so: "); int ts2 = sc.nextInt();
		System.out.print("Nhap mau so: "); int ms2 = sc.nextInt();
		PS ps2 = new PS(ts2, ms2);
		
		System.out.println("Cong: " + ps1 + " + " + ps2 + " = " + ps1.add(ps2).rutGon());
		System.out.println("Tru: " + ps1 + " - " + ps2 + " = " + ps1.sub(ps2).rutGon());
		System.out.println("Nhan: " + ps1 + " * " + ps2 + " = " + ps1.mul(ps2).rutGon());
		System.out.println("Chia: " + ps1 + " / " + ps2 + " = " + ps1.div(ps2).rutGon());
	}

}