
import java.util.Scanner;

public class Countwords {
    public static void main(String[] args) 
    {
        Scanner s=new Scanner(System.in);
        System.out.println("Enter the sentence:");
        String sen=s.nextLine();
        int n=sen.length();
        int count=0;
        
        for (int i =0;  i < n-1 ;i++){
            
            if (' '==(sen.charAt(i)))
            {
                if(' '==(sen.charAt(i+1)))
                {
                 continue;
                }
                else
                {
                    count=count+1;
                }
                
            }
            else  
                {
                    continue;
                }
        }
System.out.println("No of words:"+(count+1));
          
        }
    }
    

