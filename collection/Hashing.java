package collection;

import java.util.*;

public class Hashing {

    public static void main(String[] args) {
        HashMap<String, Integer> map = new HashMap<>();

        map.put("Company", 6);
        map.put("Prince", 5);
        map.put("Aman", 4);
        map.put("Paras", 3);
        map.put("Saurabh", 2);
        map.put("Gaurav", 1);
        map.put("Dipanshu", 5);

        //System.out.println(map);

        // Search

        // if (map.containsKey("Company")) {
        //     System.out.println(" key Present in the Map ");
        // } else {
        //     System.out.println("key is not present in the map ");
        // }
        // System.out.println(map.get("Company"));
        // System.out.println(map.get("India"));


        // int arr[]= {34, 56, 78 ,46};
        // // for (int i=0; i<arr.length; i++){
        // //     System.out.println(arr[i]+" ");
        
        //      for(int value: arr){
        //         System.out.println(value+" ");
        //      }

       // for(int value: arr){
        // for(Map.Entry<String, Integer> e: map.entrySet()){
        //  System.out.println(e.getKey());
        //  System.out.println(e.getValue());
        // }

        map.remove("Company");
        System.out.println(map);
            }
        }
    

