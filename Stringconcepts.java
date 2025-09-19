import java.util.Scanner;

public class Stringconcepts {
    public static void main(String[] args) {
        // String s="Sumit";
        // String s1="sumit";
        // System.out.println(s.compareTo(s1));
        Scanner sc = new Scanner(System.in);
        int count = 0;
        System.out.println("Enter the String:");
        String s = sc.nextLine();
        for (int i = 0; i < s.length(); i++) {
            char s2 = s.charAt(i);
            if (s2 == 'a' || s2 == 'A' || s2 == 'e' || s2 == 'E' || s2 == 'I' || s2 == 'i' || s2 == 'o' || s2 == 'O'
                    || s2 == 'u' || s2 == 'U') {
                count = count + 1;
            }

        }
        System.out.println("Number of vowels:" + count);
    }
}