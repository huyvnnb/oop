package lab62;

public class Client {

    public static void main(String[] args) {
        Shape[] figures = new Shape[4];
        
        Shape line = new Line();
        Shape circular1 = new Circular();
        Shape circular2 = new Circular();
        Composite composite = new Composite();
        
        for(int i=0; i<3; i++){
            composite.add(new Line());
        }
        composite.add(new Circular());
        
        figures[0] = line;
        figures[1] = circular1;
        figures[2] = circular2;
        figures[3] = composite;
        
        for(Shape shape : figures){
            shape.draw();
        }
        
        System.out.println("Thuc hien doi mau dong bo");
        for(Shape shape : figures){
            shape.setColor(10);
        }
        
        System.out.println("Xoay mot goc 90 do cac shape trong figure");
        for(Shape shape : figures){
            shape.rotate(90);
        }
    }
    
}
