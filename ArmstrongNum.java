import java.util.Scanner;
public class ArmstrongNum {
    
public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
         // 3. Armstrong Number for three number

        // System.out.println("Enter the number:");
        // int num=sc.nextInt();
        // int s=num;
        // int temp=0;
        // while(num>0)
        // {int r=num%10;
        // temp=temp+(r*r*r);
        // num=num/10;
        // }
        // if (temp==s)
        // {
        // System.out.println("armstrong");
        // }
        // else
        // {
        // System.out.println("Not armstrong");
        // }

       // 4. Armstrong for any given number

        System.out.println("Enter the number:");
        int num = sc.nextInt();
        int s = num;
        int temp = 0;
        int len = 0;
        int temp1 = 1;
        while (temp1 <= num) {
            len += 1;
            temp1 = temp1 * 10;
        }
        while (num > 0) {
            int r = num % 10;
            r = (int) Math.pow(r, len);
            temp = temp + r;
            num = num / 10;
        }
        System.out.println("number is:" + temp);
    }
}
