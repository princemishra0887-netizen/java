package collection;

import java.util.*;

public class Removecommonelement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Integer> list1 = new ArrayList<>();
          List<Integer> list2 = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            list1.add(sc.nextInt());
        }
        for(int i=0; i<5; i++){
            list2.add(sc.nextInt());
        }
        list1.removeAll(list2);
        System.out.println(list1);
         list2.removeAll(list1);
        System.out.println(list2);
    }
}
