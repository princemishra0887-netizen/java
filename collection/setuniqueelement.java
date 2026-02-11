package collection;

import java.util.*;

public class setuniqueelement {
    Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Set<Integer> set = new HashSet<>();
        // set.add(1);
        // set.add(2);
        // set.add(2);
        // set.add(3);
        // set.add(4);
        // set.add(4);
        // set.add(5);
        // set.add(5);
        // System.out.println(set);

        for (int i = 0; i < n; i++) {
            int num = sc.nextInt();
            set.add(num);
        }
        System.out.println("unique element" + set);

    }
}
