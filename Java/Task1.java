import java.util.Arrays;
import java.util.Scanner;
import java.util.Stack;
import java.util.*;

public class Task1 {
    public static void main() {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        int nextGreatest[]=new int[n];
        Arrays.fill(nextGreatest,-1);
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        //task1
        int idx1=-1,idx2=-1,res=0;
        int l=0,h=n-1;
        while(l<h){
            int profit = 0;
            if(arr[h]>arr[l]){
                profit = Math.max(profit,arr[h]-arr[l]);
                if(res<profit){
                    res=profit;
                   idx1 = l+1;
                    idx2 = h+1;
                }
                h--;
            }
            else{
                l++;
            }
        }
        System.out.println(res+" "+(idx1)+" "+(idx2));
        //task2
         int maxProfit=0;
        Stack<Integer> st=new Stack<>();
        st.push(0);
        for(int i=1;i<n;i++)
        {
            while(!st.isEmpty()&&arr[i]>arr[st.peek()])
            {
                nextGreatest[st.peek()]=arr[i];
                st.pop();
            }
            st.push(i);
        }
        int idx=-1;
        for(int i=0;i<n;i++)
        {
            if(nextGreatest[i]!=-1&&idx!=arr[i])
            {
                maxProfit+=nextGreatest[i]-arr[i];
                idx=nextGreatest[i];
            }
        }
        System.out.println(maxProfit);
    }
}
