package lab5;

public class Teacher extends Person{
    private String rank;

    public Teacher(String name, String address, String department, String rank) {
        super(name, address, department);
        this.rank = rank;
    }
    
    @Override
    public void print(){
        super.print();
        System.out.println("Cap bac: " + rank);
    }

    public String getRank() {
        return rank;
    }

    public void setRank(String rank) {
        this.rank = rank;
    }
}
