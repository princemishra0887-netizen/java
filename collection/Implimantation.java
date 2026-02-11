package collection;

import java.util.*;

public class Implimantation {
    public static void main(String[] args) {

        HashMap< String, Integer > map = new HashMap<>();

        map.put("john", 1);
        map.put("jonny", 2);
        map.put("Hurry", 3);
        map.put("India", 4);
        map.put("China", 5);
        map.put("USA", 6);
        System.out.println(map);

        map.remove("China" , 5);
        System.out.println(map);
        System.out.println(map.size());
        
        // if (map.containsKey("Prince")) {
        //     System.out.println("Name is present in the map");
        // } else {
        //     System.out.println("Name is not present in the map");
        // }
    }
}
