import java.util.Scanner;

public class Userinput {
 public static void main(String[] args) {
     Scanner in =new Scanner(System.in);
System.out.println("Enter the first number:");
int s1=in.nextInt();
System.out.println("Enter the second number:");
int s2=in.nextInt();
int s3=s1+s2;
System.out.println("The sum of two number:> "+s3);
}   
}
