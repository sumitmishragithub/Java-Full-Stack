
public class RecursionPrograms {
    static void printData(int count) {
        if (count == 20) {
            return;
        }
        System.out.println("java");
        printData(count + 1);
    }

    static void printData2(int count) {
        if (count == 0) {
            return;
        }
        System.out.println(count);
        printData2(count - 1);
    }

    static void printData3(int count, int n) {
        if (count > n) {
            return;
        }
        System.out.println(count);
        printData3(count + 1, n);
    }
    //static int r=0;
    static void printData4(int count) {
        if (count == 0) {
            return;
        }
        printData4(count - 1);
        System.out.println(count);       
    }

    public static void main(String[] args) {
        // RecursionPrograms.printData(0);
         RecursionPrograms.printData2(5);
        // RecursionPrograms.printData3(1,5);
       // RecursionPrograms.printData4(5);
    }

}
