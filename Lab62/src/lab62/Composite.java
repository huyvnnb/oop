package lab62;

import java.util.ArrayList;
import java.util.List;

public class Composite extends Shape{
    private List<Shape> shapes;
    
    public Composite(){
        this.color = 0;
        this.shapes = new ArrayList<>();
    }
    
    public Composite(int color){
        super(color);
        this.shapes = new ArrayList<>();
    }

    @Override
    public void draw() {
        System.out.println("Ve mot composite");
        for(Shape shape : shapes) {
            shape.draw();
        }
    }

    @Override
    public void rotate(int angle) {
        System.out.println("Dang xoay composite goc " + angle + " do");
        for(Shape shape : shapes){
            shape.rotate(angle);
        }
    }

    @Override
    public void moveLeft(int point) {
        System.out.println("Di chuyen composite sang trai");
        for(Shape shape : shapes){
            shape.moveLeft(point);
        }
    }

    @Override
    public void setColor(int color) {
        System.out.println("Doi mau composite");
        for(Shape shape: shapes){
            shape.setColor(color);
        }
    }
    
    
    public void add(Shape shape){
        this.shapes.add(shape);
//        if(shape instanceof Line)
//            System.out.println("Da them Line vao composite");
//        else if(shape instanceof Circular){
//            System.out.println("Da them Circular vao composite");
//        }
//        else {
//            System.out.println("Da them Shape moi vao composite");
//        }
    }
    
    public void remove(Shape shape){
        shapes.remove(shape);
        System.out.println("Da loai bo Shape ra khoi composite");
    }
    
    public Shape getChild(int id){
        if(id >= 0 && id < shapes.size()){
            return shapes.get(id);
        }
        return null;
    }
}
