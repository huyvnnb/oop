
package btstream;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class TestWriteObject {
    public static void main(String[] args) {
        Student[] students = new Student[]{
            new Student("Lan", 10),
            new Student("Nam", 20)
        };
        
        try {
            FileOutputStream fout = new FileOutputStream("student.bin");
            ObjectOutputStream out = new ObjectOutputStream(fout);
            
            for(int i=0; i<students.length; i++){
                out.writeObject(students[i]);
            }
            out.close();
            System.out.println("Ghi object thanh cong");
        }
        catch (IOException e){
            e.printStackTrace();
        }
    }
}
