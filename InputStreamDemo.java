import java.io.*;

public class InputStreamDemo {
    public static void main(String[] args) throws Exception {
        InputStream in = new FileInputStream("D:\\Main java\\Input.text");
        int data;
        while ((data = in.read()) != -1) {
            System.out.print((char) data);
        }
        in.close();
    }

}
