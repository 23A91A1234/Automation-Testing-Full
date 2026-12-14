package Exceptionhandling;
//stack Trace
/*
Exception name- java.lang.ArthematiicException
Exception message -/ by zero
which line number
Methods Info
 */

import java.io.IOException;

public class Program1 {

    public static void main(String[] args) throws IOException {
        try {
            System.out.println("Program execution started");
            int n1 = 5;
            int n2 = 0;
            int result = n1 / n2;
            System.out.println("output is : " + result);
            System.out.println("program execution end");
        }
        catch(ArithmeticException e)
        {
            System.out.println(e.toString());
            //write a logic to enetr this message into the log
            throw e;
        }
        finally{
            System.out.println("This is finally");
        }
        System.out.println("This is End");
    }
}
