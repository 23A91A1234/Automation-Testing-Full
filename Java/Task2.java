import java.util.Scanner;
import java.util.Stack;

public class Task2 {
    public static void main(String[] args) {
        Stack<Character> st = new Stack<>();
        String str;
        Scanner sc=new Scanner(System.in);
        str=sc.nextLine();
        int depth=0;
        boolean flag=false;
        for(int i=0;i<str.length();i++)
        {
            if(str.charAt(i)=='{'||str.charAt(i)=='['||str.charAt(i)=='(')
            {
                st.push(str.charAt(i));
                depth++;
            }
            else
            {
                if(!st.isEmpty()&&str.charAt(i)=='}'&&st.peek()=='{')
                {
                    st.pop();
                }
                else if(!st.isEmpty()&&str.charAt(i)==']'&&st.peek()=='[')
                {
                    st.pop();
                }
                else if(!st.isEmpty()&&str.charAt(i)==')'&&st.peek()=='(')
                {
                    st.pop();
                }
                else
                {
                    System.out.println("Invalid "+i);
                    flag=true;
                    break;
                }
            }
        }
        if(!st.isEmpty()&&!flag)
        {
            System.out.println("Invalid "+0);
        }
        else if(!flag)
        {
            System.out.println("Valid "+depth);
        }
    }
}
