
package lab5;

import java.util.Scanner;


public class Lab5 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Teacher teacher = new Teacher("Nguyen Van A", "Ha Noi", "CNTT", "TS");
        Class myClass = new Class("L05", teacher);
        
        int choice;
        do {
            System.out.println("\n===== MENU QUAN LY LOP HOC =====");
            System.out.println("1. Hien thi danh sach sinh vien lop " + myClass.getName());
            System.out.println("2. Hien thi thong tin Giao vien Chu nhiem");
            System.out.println("3. Hien thi thong tin sinh vien theo STT");
            System.out.println("4. Them sinh vien vao lop");
            System.out.println("5. Xoa sinh vien khoi lop");
            System.out.println("0. Thoat chuong trinh");
            System.out.println("===================================");
            
            System.out.print("Nhap lua chon cua ban: ");
            choice = sc.nextInt();
            sc.nextLine();
            
            switch (choice) {
                case 1:
                    myClass.printList();
                    break;
                case 2:
                    System.out.println("\n*** THONG TIN GIAO VIEN CHU NHIEM ***");
                    myClass.getAdvisor().print();
                    break;
                case 3:
                    System.out.print("Nhap STT cua sinh vien muon hien thi: ");
                    int stt = sc.nextInt();
                    sc.nextLine();
                    if(stt > myClass.getNumOfStudents() || stt <= 0){
                        System.out.println("Khong co sinh vien nao co STT " + stt);
                    }
                    else {
                        System.out.println("\n*** THONG TIN SINH VIEN STT " + stt + " ***");
                        myClass.getStudentList().get(stt - 1).print();
                    }
                    break;
                case 4:
                    System.out.println("\nTHEM SINH VIEN VAO LOP " + myClass.getName() + ", VUI LONG NHAP DAY DU THONG TIN");
                    System.out.print("Nhap ten: "); String name = sc.nextLine();
                    System.out.print("Nhap dia chi: "); String address = sc.nextLine();
                    System.out.print("Nhap ten mon hoc: "); String department = sc.nextLine();
                    Student newStudent = new Student(name, address, department);
                    myClass.addStudent(newStudent);
                    break;
                case 5:
                    System.out.println("\nXOA SINH VIEN");
                    System.out.print("Nhap ten sinh vien can xoa: ");
                    String studentName = sc.nextLine();
                    myClass.removeStudent(studentName);
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Lua chon khong hop le");
                    break;
            }
        } while(choice != 0);
        
        System.out.println("Chuong trinh ket thuc. Hen gap lai!");
        sc.close();
    }
    
    
}
