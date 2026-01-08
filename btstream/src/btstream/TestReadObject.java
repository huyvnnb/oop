
package btstream;

import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class TestReadObject {
    public static void main(String[] args) {
        Student s = null;
        try {
            FileInputStream fin = new FileInputStream("student.bin");
            ObjectInputStream in = new ObjectInputStream(fin);
            
            while(true){
                s = (Student) in.readObject();
                System.out.println(s);
            }
        }
        catch (EOFException e){
            
        }
        catch (ClassNotFoundException e){
            System.out.println("Khong the tao object");
        }
        catch (IOException e){
            e.printStackTrace();
        }
    }
}
