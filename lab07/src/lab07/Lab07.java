package lab07;

import java.util.Scanner;

public class Lab07 {
    public static void main(String[] args) {
        boolean running = true;
        Scanner sc = new Scanner(System.in);
        Account account = null;
        while(running) {
            System.out.println("------ BANK ACCOUNT --------");
            System.out.println("1. Tao tai khoan moi (Fee, NickleNDime, Gambler)");
            System.out.println("2. Gui tien (Deposit)");
            System.out.println("3. Rut tien (Withdraw)");
            System.out.println("4. Hien thi so du va phi");
            System.out.println("5. Ket thuc thang (End Month)");
            System.out.println("0. Thoat chuong trinh");
            System.out.print("Nhap lua chon cua ban: ");
            
            int choice = Integer.parseInt(sc.nextLine());
            
            switch (choice) {
                case 1:
                    System.out.println("----- Chon loai tai khoan ------");
                    System.out.println("1. Fee");
                    System.out.println("2. NickleNDime");
                    System.out.println("3. Gambler");
                    System.out.print("Nhap lua chon cua ban: ");
                    int optionChoice = Integer.parseInt(sc.nextLine());
                    String type = "";
                    switch (optionChoice) {
                        case 1:
                            type = "fee";
                            break;
                        case 2:
                            type = "nicklendime";
                            break;
                        case 3:
                            type = "gambler";
                            break;
                        default:
                            System.out.println("Lua chon khong hop le");
                            break;
                    }
                    System.out.print("Nhap so tien gui: "); double initialAmount = Double.parseDouble(sc.nextLine());
                    account = Account.createAccount(type, initialAmount);
                    if(account != null){
                        System.out.println("Da tao tai khoan thanh cong");
                    }
                    else {
                        System.out.println("Tao tai khoan that bai");
                    }
                    break;
                case 2:
                    if(account == null){
                        System.out.println("Vui long tao tai khoan truoc");
                        break;
                    }
                    System.out.print("Nhap so tien gui: "); double depositAmount = Double.parseDouble(sc.nextLine());
                    account.deposit(depositAmount);
                    System.out.println("Da gui tien vao tai khoan");
                    break;
                case 3:
                    if(account == null){
                        System.out.println("Vui long tao tai khoan truoc");
                        break;
                    }
                    System.out.print("Nhap so tien can rut: "); double withdrawAmount = Double.parseDouble(sc.nextLine());
                    account.withdraw(withdrawAmount);
                    break;
                case 4:
                    if(account == null){
                        System.out.println("Vui long tao tai khoan truoc");
                        break;
                    }
                    System.out.println("So du trong tai khoan: " + account.getBalance());
                    System.out.println("So giao dich thuc hien: " + account.getTransactions());
                    break;
                case 5:
                    if(account == null){
                        System.out.println("Vui long tao tai khoan truoc");
                        break;
                    }
                    System.out.println("Bao cao cuoi thang");
                    account.endMonth();
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    System.out.println("Lua chon khong hop le");
            }
        }
        
    }
    
}
