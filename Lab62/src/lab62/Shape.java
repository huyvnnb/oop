package lab62;

public abstract class Shape {
    protected int color;
    
    public Shape(){
        this.color = 0;
    }
    
    public Shape(int color) {
        this.color = color;
    }
    
    
    public abstract void draw();
    public abstract void rotate(int angle);
    public abstract void moveLeft(int point);
    public abstract void setColor(int color);
}
