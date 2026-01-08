public class MyDate {
	private int day, month, year;
	public MyDate(){
	
	}
	
	public MyDate(int day, int month, int year){
		this.day = day;
		this.month = month;
		this.year = year;
	}
	
	public MyDate(MyDate d){
		this.day = d.day;
		this.month = d.month;
		this.year = d.year;
	}
	
	public void setDay(int day){
		this.day = day;
	}
	public void setMonth(int month){
		this.month = month;
	}
	public void setYear(int year){
		this.year = year;
	}
	public int getDay(){
		return this.day;
	}
	public int getMonth(){
		return this.month;
	}
	public int getYear(){
		return this.year;
	}
	
	public String fullDate(){
		String result = "Ngay " + this.day + " thang " + this.month + " nam " + this.year;
		return result;
	}
	
	public static void main(String[] args){
		MyDate d = new MyDate(11, 4, 2025);
		System.out.print("Ngay " + d.getDay());
		System.out.println(d.fullDate());
	}
}
