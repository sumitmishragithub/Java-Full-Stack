public class CallStack {
    static int r = 0;
    static void printData4(int count) {
        if (count == 0) {
            return;
        }
        printData4(count - 1);
        System.out.println(r = r + count);
    }

    public static void main(String[] args) {
        CallStack.printData4(5);
    }

}
