package lab5;

public class Student extends Person{
    private Class studentClass;
    
    public Student(String name, String address, String department) {
        super(name, address, department);
        this.studentClass = null;
    }

    public Student(String name, String address, String department, Class studentClass) {
        super(name, address, department);
        this.studentClass = studentClass;
    }

    @Override
    public void print() {
        super.print();
        String lop = (this.studentClass != null) ? this.studentClass.getName() : "Chua xep lop";
        System.out.println("Lop: " + lop);
    }

    
    public Class getStudentClass() {
        return studentClass;
    }

    public void setStudentClass(Class studentClass) {
        this.studentClass = studentClass;
    }
}
