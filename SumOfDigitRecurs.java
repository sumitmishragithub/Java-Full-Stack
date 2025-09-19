public class SumOfDigitRecurs {
    static int printData4(int n) {
        if (n == 0) {
            return 0;
        }
        return n%10+(printData4(n/10));
        
    }
    public static void main(String[] args) {
       int sum= SumOfDigitRecurs.printData4(12345);
        System.out.println(sum);
    }
    
}
