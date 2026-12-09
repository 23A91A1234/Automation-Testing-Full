public class Procedure {
        static int Employee_id=1;
        static String name="Bhavana";
        static String mail="bhavanasivasrimalireddy@gmail.com";
        static void calculate_Salaray()
        {
            double h=10000;
            System.out.println("salary of the employee "+Employee_id+  " is "+h );
        }
        static void display()
        {
            System.out.println("Employee ID : "+ Employee_id);
            System.out.println("Employee Name  : "+name);
            System.out.println("Employee Mail ID : "+mail);
        }
    public static void main(String args[])
    {
        display();
        calculate_Salaray();
    }
}
