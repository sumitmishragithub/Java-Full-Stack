import java.util.*;
public class Swapping{
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter a number:");
    int n=sc.nextInt();
    //   int len=0;
    //    int temp=1;
    //    while(temp<=n)
    //    {
    //     len+=1;
    //     temp=temp*10;
    //    }

    // for(int i=1;i<=len;i++)
    //   { int s=n%10;
    //     n=n/10;
    //     double j=n%(Math.pow(10,(len-2)));
    //     double k=n/(Math.pow(10,(len-2)));
    //     double cl=((s*Math.pow(10,(len-2))+j)*10)+k;
    //     System.out.println((int)cl);
    //     n=(int)cl;
//        }

// >>>>>>  roatating a number 12345 to 23451,34512....

       int len=0;
       int temp=1;
       while(temp<=n)
       {
        len+=1;
        temp=temp*10;
       }
      System.out.println("How many times want to rotate:");
      int rotate=sc.nextInt();
      int cl=0;
      if(rotate<0)
      {
        rotate=rotate+len;
      }     
       for(int i=1;i<=rotate;i++)
       //   for(int i=1;i<=len;i++)    
      { 
        double k=n/(Math.pow(10,(len-1)));
        double j=n%(Math.pow(10,(len-1)));
        cl=(int)j*10 +(int)k;
        //System.out.println((int)cl);
        n=cl;
      }
      System.out.println("After rotating the number:"+n);
    }
} 