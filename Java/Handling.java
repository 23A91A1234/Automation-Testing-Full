class Account{
    private double Balance=10000;
    void withdraw(double amount) throws InsufficientBalanceException
    {
        if(amount<0)
        {
            throw new IllegalArgumentException("Negative values cannot be accepted");
        }
        else if(Balance<amount)
        {
            throw new InsufficientBalanceException("Check the Balance");
        }
        else
        {
            Balance=Balance-amount;
            System.out.println("Amount debited successfully");
        }

    }
}
public class Handling {
    public static void main(String[] args) {
            try{
//                Account ac1=new Account();
//                ac1.withdraw(50000);
                Account ac2=new Account();
                ac2.withdraw(5000);
            }
            catch (Exception e)
            {
                System.out.println(e.getMessage());
            }

    }
}
