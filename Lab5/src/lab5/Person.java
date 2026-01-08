package lab5;

public class Person {
    private String name;
    private String address;
    private String department;

    public Person(String name, String address, String department) {
        this.name = name;
        this.address = address;
        this.department = department;
    }
    
    public void print() {
        System.out.println("--- Thong tin co ban ---");
        System.out.println("Ten: " + this.name);
        System.out.println("Dia chi: " + this.address);
        System.out.println("Bo mon: " + this.department);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    } 
}

