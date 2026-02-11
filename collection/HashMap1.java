package collection;

import java.util.*;

public class HashMap1 {
    public static void main(String[] args) {

        HashMap<Integer, Character> map = new HashMap<>();

        map.put(1, 'A');
        map.put(2, 'B');
        map.put(3, 'C');
        map.put(1, 'D');
        System.out.println(map);
    }
}
