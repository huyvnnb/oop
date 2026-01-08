
package btstream;

import java.io.Serializable;

public class Student implements Serializable{
    private String name;
    private float score;

    public Student(String name, float score) {
        this.name = name;
        this.score = score;
    }

    @Override
    public String toString() {
        return "Student{" + "name=" + name + ", score=" + score + '}';
    }
    
    
}
