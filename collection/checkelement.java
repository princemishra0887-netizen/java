package collection;

import java.util.*;

public class checkelement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Set<String> set = new LinkedHashSet();
        int num = sc.nextInt();
        for (int i = 0; i < num; i++) {
            set.add(sc.next());
        }
        System.out.print("enter check element ");
        String check = sc.next();
        System.out.println(check + "is present in the set ");

    }
}
