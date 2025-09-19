
import java.util.*;

class Conditionals{
    public static void main(String[] args) {
        Scanner s =new Scanner(System.in);
        String s2;
        int s1; 
        System.out.println("Enter the Gender:");
        s2=s.next();
        System.out.println("Enter the age:");
        s1=s.nextInt();
        
  if(s2.equals("male"))
  {if(s1>=21)
    {
    System.out.println("You are eligible for marriage");
  }   
    else 
    {
    System.out.println("You are not eligible for marriage");
}}
else if(s2.equals("female"))
{
    if(s1>=18)
    {
        System.out.println("You are eligible for marriage");
    }
    else{
    System.out.println("You are not eligible for marriage");
}
}
else{
    System.out.println("Enter the correct gender");
}

}}