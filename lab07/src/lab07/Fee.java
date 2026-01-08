package lab07;

public class Fee extends Account{
    private final double FEE_ACCOUNT_CHARGE = 5.0;
        
    public Fee(double balance){       
        super(balance);
    }

    @Override
    public double endMonthCharge() {
        return FEE_ACCOUNT_CHARGE;
    }
    
    
}
