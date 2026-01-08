
package lab5;

import java.util.ArrayList;
import java.util.List;

public class Class {
    private String name;
    private List<Student> studentList;
    private int numOfStudents;
    private Teacher advisor;

    public Class(String name, List<Student> studentList, int numOfStudents, Teacher advisor) {
        this.name = name;
        this.studentList = studentList;
        this.numOfStudents = numOfStudents;
        this.advisor = advisor;
    }
    
    public Class(String name, Teacher advisor){
        this.name = name;
        this.advisor = advisor;
        this.studentList = new ArrayList<>();
        this.numOfStudents = 0;
    }
    
    public void addStudent(Student student){
        if(student != null){
            this.studentList.add(student);
            this.numOfStudents++;
            student.setStudentClass(this);
            System.out.println("-> Da them SV " + student.getName() + " vao lop " + this.name);
        }
    }
    
    public void removeStudent(String studentName){
        Student student = null;
        for(Student s : studentList){
            if(s.getName().equals(studentName)){
                student = s;
                break;
            }
        }
        if(student == null){
            System.out.println("Khong ton sai sinh vien co ten: " + studentName);
            return;
        }
        studentList.remove(student);
        this.numOfStudents--;
        System.out.println("Da loai sinh vien " + studentName);
    }
    
    public void printList() {
        System.out.println("\n=============================================");
        System.out.println("DANH SACH LOP: " + this.name);
        System.out.println("Si so: " + this.numOfStudents + " sinh vien");
        System.out.println("GVCN: " + advisor.getRank() + ". " + advisor.getName());
        System.out.println("=============================================");

        if (studentList.isEmpty()) {
            System.out.println("\nLop chua co sinh vien.");
            return;
        }

        int count = 1;
        for (Student student : studentList) {
            System.out.println("\n====================================");
            System.out.println("--- Sinh vien #" + (count) + " ---");
            student.print();
            count++;
        }
        System.out.println("=============================================");
    }

    public String getName() {
        return name;
    }

    public List<Student> getStudentList() {
        return studentList;
    }

    public int getNumOfStudents() {
        return numOfStudents;
    }

    public Teacher getAdvisor() {
        return advisor;
    }
}
