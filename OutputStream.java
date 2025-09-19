import java.io.*;
public class OutputStream {
    public static void main(String[] args) throws Exception {
     PrintStream out=new PrintStream(new File("D:\\Main java\\output.text")) ;;
     System.setOut(out);
     out.println("Sumit mishra....");  
    }
    
}
