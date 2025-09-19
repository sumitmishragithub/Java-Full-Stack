import java.io.PrintStream;
public class WithoutSystemOut {
public static void main(String[] args) {
    PrintStream ps=System.out;
    ps.println("hello");
}
    
}
