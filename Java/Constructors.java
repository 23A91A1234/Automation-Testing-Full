class student {
    //Constructor chaining --> calling one constructor inside another class.
    //constructor overaloading --> same methos signature but differ in number of parameters r order of parameters.

    int RollID;
    String name;
    String Department;
    int marksScored;

    student(int RollID, String name) {
        this.RollID = RollID;
        this.name = name;
    }

    student(int RollID, String name, String Department) {
//        this.RollID=RollID;
//        this.name=name;
        this(RollID, name);
        this.Department = Department;
    }

    student(int RollID, String name, String Department, int marksScored) {
        this(RollID, name, Department);
//        this.RollID=RollID;
//        this.name=name;
//        this.Department=Department;
        this.marksScored = marksScored;
    }
    void displayDetails()
    {
        System.out.println("Student Roll No : "+RollID);
        System.out.println("Student Name : "+name);
        System.out.println("Student Department : "+Department);
        System.out.println("Student Marks : "+marksScored);
    }
// if you see initializing is same for same variables in some constructors so here code is repeating so here comes the topic of this.
//this is used for two things
//1. to differentiate the variables of class and present object if they have same names.
//2.ro call the constructor of the same object into another constructor for code reusability.
//keep in mind that this method should be called in the first line of the constructor.
}
public class Constructors {
    public static void main(String[] args) {
        student s1 = new student(1, "Bhavana", "IT", 968);
        s1.displayDetails();
    }
}
