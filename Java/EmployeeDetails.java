// class Employee{
//    int employeeID;
//    String name;
//    double basicSalary;
//    double bonus;
//    Employee(int employeeID,String name,double basicSalary,double bonus)
//    {
//        this.employeeID=employeeID;
//        this.name=name;
//        this.basicSalary=basicSalary;
//        this.bonus=bonus;
//    }
//    boolean isValidSalary()
//    {
//        return basicSalary>=0&&bonus>=0;
//    }
//    double calculateSalary()
//    {
//        if(!isValidSalary())
//        {
//            System.out.println("Invalid Salary or bonus please check it out !!");
//            return 0;
//        }
//        return basicSalary+bonus;
//    }
//    void displayDetails()
//    {
//        System.out.println("Employee ID : "+employeeID);
//        System.out.println("Employee Name : "+name);
//        double salary=this.calculateSalary();
//        System.out.println("Employee Salary : "+salary);
//    }
//}
//public class EmployeeDetails {
//    public static void main(String args[])
//    {
//        Employee e1=new Employee(1,"bhavana",30000,10000);
//        e1.displayDetails();
//        Employee e2=new Employee(2,"bhuvan",0,0);
//        e2.displayDetails();
//    }
//}
