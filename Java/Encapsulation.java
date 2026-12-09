//Encapsulation
//--> It is process of wrapping data and methods into single unit called Class and restricting access to the data.
class Customer{
    static int customers=1;
    int CustomerID;
    String name;
//    double balance;
    private double balance;
    Customer(String name,double balance)
    {
        this.CustomerID=customers;
        this.name=name;
        this.balance=balance;
        customers++;
    }
    void setSalary(int amount)
    {
        if(amount>0) balance+=amount;
        else System.out.println("invalid amount");
    }
    double getSalary()
    {
        return balance;
    }
}
public class Encapsulation {
    public static void main(String args[])
    {
        Customer c1= new Customer("Bhavana",100000);
        System.out.println("Before updation balance of Customer "+c1.CustomerID+" is : "+c1.getSalary());
        c1.setSalary(-100000);
        System.out.println("After updation balance of Customer "+c1.CustomerID+" is : "+c1.getSalary());
        //so here the secret information is easily available to the outside environment and aslo it is easily be upadating so to avoid this there is a concept data hiding through Access Specifiers that make sensitive infromation as private.
        System.out.println("CustomerID : "+c1.CustomerID);
        Customer c2=new Customer("Mounika",200000);
        System.out.println("CustomerID : "+c2.CustomerID);


    }
}
