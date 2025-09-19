import java.util.*;
public class First {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        System.out.println("Enter the first value:");
        int n1=s.nextInt();
        System.out.println("Enter the second Number:");
        int n2=s.nextInt();
        System.out.println("Enter the third Number:");
        int n3=s.nextInt();
        System.out.println("Enter the third number:");
        int n4=s.nextInt();
        if(n1>n2 && n1>n3 && n1>n4)
        {
            System.out.println("first value is greatest");
        }
        else if (n2>n3&&n2>n4)
        {
            System.out.println("Second value is greatest");

        }
        else if(n3>n4)
        {
            System.out.println("third value is greatest");
        }
        else 
        {
            System.out.println("last is greatest");
        }

    }
}