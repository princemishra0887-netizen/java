package collection;

import java.util.*;


public class ArrayList1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Integer> list = new ArrayList<>();
        for (int i = 0; i < 5
        ; i++) {
            list.add(sc.nextInt());
        }
        int x = 30;
        if (list.contains(x)) {
            System.out.println("Element found at all " + list.indexOf(x));

        } else {
            System.out.println("Element found not at all " + list);
        }
    }
}