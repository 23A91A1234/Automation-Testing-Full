package FilesHandling;

public class lambdaFunctions {
    public static void main(String[] args) {
        Audi a=new Audi();
        a.drive(50,"Audi");
        Car c1=new Car(){
            public void drive(int speed,String s){
                System.out.println("Driving the BMW");
            }
        };
        c1.drive(70,"BMW");
        //Lambda expression with anonymus function
        Car c2=(speed,s)->{
            if(speed>100){
                System.out.println("Speed driving");
            }
            System.out.println("Driving the TATA");
        };
        c2.drive(80,"TATA");
    }
}
class Audi implements Car
{
    public void drive(int speed,String model)
    {
        System.out.println("driving the Audi");
    }
}
interface Car{
    public void drive(int speed,String model);
}
