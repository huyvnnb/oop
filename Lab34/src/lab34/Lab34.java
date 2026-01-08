package lab34;

import java.util.Scanner;

/**
 *
 * @author ASUS
 */
public class Lab34 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice = 0;
        Stack st = new Stack();
        do {
            System.out.println("\n============== MENU =====================");
            System.out.println("1. Hien thi stack");
            System.out.println("2. So luong phan tu trong stack");
            System.out.println("3. Them phan tu vao stack");
            System.out.println("4. Loai bo phan tu khoi stack");
            System.out.println("5. Tim kiem phan tu");
            System.out.println("0. Ket thuc chuong trinh");
            System.out.println("===========================================");
            
            System.out.print("Nhap lua chon: "); choice = sc.nextInt(); sc.nextLine();
            
            switch(choice) {
                case 1:
                    st.display();
                    break;
                case 2:
                    System.out.println("\nKich thuoc stack: " + st.numOfElement());
                    break;
                case 3:
                    System.out.println("Nhap gia tri can them: ");
                    int value = sc.nextInt(); sc.nextLine();
                    st.push(value);
                    break;
                case 4:
                    int popValue = st.pop();
                    if(popValue == -1){
                        System.out.println("Stack rong");
                    }
                    else {
                        System.out.println("Da loai bo phan tu " + popValue + " ra khoi Stack");
                    }
                    break;
                case 5:
                    System.out.println("Nhap gia tri can tim: ");
                    int searchValue = sc.nextInt(); sc.nextLine();
                    int result = st.search(searchValue);
                    if(result == 0){
                        System.out.println("Khong tim thay gia tri " + searchValue);
                    }
                    else {
                        System.out.println("Tim thay gia tri " + searchValue + " tai vi tri: " + result);
                    }
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Lua chon khong hop le");
                    break;
            }
            
        } while (choice != 0);
    }
    
}
