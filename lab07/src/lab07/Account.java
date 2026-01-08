
package lab07;

public abstract class Account {
    protected double balance;
    protected int transactions;
    
    
    public Account(double balance) {
        if(balance < 0){
            throw new IllegalArgumentException("So tai khoan phai >= 0");
        }
        this.balance = balance;
        this.transactions = 0;
    }
    
    public void deposit(double amount){
        this.balance += amount;
        this.transactions += 1;
    }
    public void withdraw(double amount){
        double fee = endMonthCharge();
        if(amount + fee > this.balance){
            System.out.println("Tai khoan khong do so du");
            return;
        }
        this.balance -= amount;
        this.transactions += 1;
        System.out.printf("Da thuc hien rut $%.2f\n", amount);
    }
    
    public void endMonth(){
        double fee = endMonthCharge();
        this.balance -= fee;
        System.out.println("So tien con lai trong tai khoan: " + this.balance);
        System.out.println("So giao dich thuc hien: " + this.transactions);
        this.transactions = 0;
    }   
    
    public abstract double endMonthCharge();
    
    public static Account createAccount(String type, double initialAmount){
        switch (type.toLowerCase()) {
            case "fee":
                if(initialAmount < 5){
                    System.out.println("Phai nap it nhat $5 cho tai khoan Fee");
                    return null;
                }
                return new Fee(initialAmount);
            case "nicklendime":
                return new NickleNDime(initialAmount);
            case "gambler":
                return new Gambler(initialAmount);
            default:
                System.out.println("Lua chon khong hop le");
                return null;
        }
    }

    public double getBalance() {
        return balance;
    }

    public int getTransactions() {
        return transactions;
    }
    
    
}
