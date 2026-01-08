package lab62;

public class Circular extends Shape{
    private double radius;
    private final double PI = 3.14;
    
    public Circular(){
        this.color = 0;
        this.radius = 0;
    }
    
    public Circular(int color){
        super(color);
        this.radius = 0;
    }
    
    public Circular(int id, int color, double radius){
        super(color);
        this.radius = radius;
    }

    @Override
    public void draw() {
        System.out.println("Ve hinh tron");
    }

    @Override
    public void rotate(int angle) {
        System.out.println("Xoay hinh tron mot goc " + angle + " do");
    }

    @Override
    public void moveLeft(int point) {
        System.out.println("Di chuyen hinh tron sang trai " + point + " don vi");
    }

    @Override
    public void setColor(int color) {
        this.color = color;
        System.out.println("Doi mau hinh tron sang mau " + color);
    }
    
    public double getArea(){
        return this.PI * this.radius * this.radius;
    }
    
}
