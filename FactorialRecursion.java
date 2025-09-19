import java.util.*;
public class FactorialRecursion {
    static int fact(int n)
    {
        if(n<=0)
        {
            return 1;
        }
        return n*fact(n-1);
    
    }
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        System.out.println("ENTER NUMBER TO BE CALCULATE FACTORIAL:");
        int n=s.nextInt();
        System.out.println("FACTORIAL IS:"+fact(n));
    } 
}