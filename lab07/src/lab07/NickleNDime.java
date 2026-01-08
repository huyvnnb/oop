package lab07;

public class NickleNDime extends Account{
    private int withdrawCount;
    private final double NICKLENDIM_CHARGE = 0.5;
    
    
    public NickleNDime(double balance){
        super(balance);
        this.withdrawCount = 0;
    }
    
    @Override
    public void withdraw(double amount){
        double fee = (this.withdrawCount + 1) * NICKLENDIM_CHARGE;
        if(amount + fee > this.balance){
            System.out.println("So du khong du de thuc hien giao dich");
            return;
        }
        this.balance -= amount;
        this.transactions += 1;
        this.withdrawCount += 1;
    }

    @Override
    public double endMonthCharge() {
        double charge = this.withdrawCount * NICKLENDIM_CHARGE;
        System.out.println("Charge: " + charge);
        System.out.println("Number of withdraw: " + this.withdrawCount);
        this.withdrawCount = 0;
        return charge;
    }
    
    
    public double getEndMonthCharge() {
        return this.withdrawCount * NICKLENDIM_CHARGE;
    }
}
