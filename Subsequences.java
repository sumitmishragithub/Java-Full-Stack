import java.util.*;

public class Subsequences {

    static void findSubSeq2(String str) {
        ArrayList<String> list = new ArrayList();
        list.add("");
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            ArrayList<String> list2 = new ArrayList();
            for (int j = 0; j < list.size(); j++) {
                list2.add(list.get(j) + ch);
            }
            list.addAll(list2);
        }
        System.out.println(list);

    }

    public static void main(String[] args) {
        Subsequences.findSubSeq2("code");
    }
}