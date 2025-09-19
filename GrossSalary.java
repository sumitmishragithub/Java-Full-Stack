import java.util.Scanner;

public class GrossSalary {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the basic salary:");
        int basic=sc.nextInt();
        double Hra=(basic* 0.20);
        double da =basic*0.50;
        System.out.println("Gross salary:"+(basic+Hra+da));
         
    }
}
