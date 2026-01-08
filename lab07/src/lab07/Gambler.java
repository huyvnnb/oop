package lab07;

import java.util.Random;

public class Gambler extends Account {
    private final double GAMBLER_FREE_CHARGE_RATE = 0.49;

    public Gambler(double balance) {
        super(balance);
    }

    @Override
    public void withdraw(double amount){
        if(this.balance < 2 * amount){
            System.out.println("Tai khoan khong du so du de chiu rui ro khi rut tien\n");
            return;
        }
        Random random = new Random();
        double randomRate = random.nextDouble();
        double fee;
        if(randomRate < GAMBLER_FREE_CHARGE_RATE){
            fee = 0;
        }
        else {
            fee = 2 * amount;
        }
        this.balance -= fee;
        this.transactions += 1;
        if(fee == 0){
            System.out.println("Chuc mung, ban khong mat tien");
        }
        else {
            System.out.println("Tiec qua, ban bi tru 2 lan tien");
        }
        System.out.printf("Ban da thuc hien rut $%.2f\n", amount);
    }
    
    @Override
    public double endMonthCharge() {
        return 0;
    }
    
}
