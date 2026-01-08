
package lab62;


public class Line extends Shape {
    private double length;
    
    public Line(){
        this.color = 0;
        this.length = 0;
    }
    
    public Line(int color){
        super(color);
        this.length = 0;
    }
    
    public Line(int color, double length){
        this.color = color;
        this.length = length;
    }
    
    @Override
    public void draw() {
        System.out.println("Ve mot duong thang");
    }

    @Override
    public void rotate(int angle) {
        System.out.println("Xoay duong thang mot goc " + angle + " do");
    }

    @Override
    public void moveLeft(int point) {
        System.out.println("Di chuyen duong thang sang trai " + point + " don vi");
    }

    @Override
    public void setColor(int color) {
        this.color = color;
        System.out.println("Da doi duong thang sang mau " + color);
    }
    
    public double getLengh(){
        return this.length;
    }
    
}
