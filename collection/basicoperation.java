 package collection;
 import java.util.*;
 public class basicoperation {
    public static void main(String[] args) {
        
    List<Integer> list =new ArrayList<>();

      int arr[]= {1,1,2,3,4,4,5,6,7,8,7,9,9};


    list.add(10);
    list.add(20);
    list.add(30);
    list.add(40); 
    list.add(50);
    System.out.println(list);
    list.remove(3);
    System.out.println(list);
    if(list.contains(20)){
       System.out.println("20 is present in the Array");
    } else{
        System.out.println("20 is not present in the Array");
    }



    list.add(1);
    list.add(2);
    list.add(2);
    list.add(4);
    list.add(4);
    list.add(6);
    list.add(7);
    list.add(8);
    list.add(5);
    list.add(5);
    list.add(17);
    System.out.println(list);
    
  

     
    int max = Collections.max(list);
    System.out.println(" Maximum element is " + max);


      for(int num : arr){
       list.add(num);
      }
      System.out.println("Unique Element" + list);
    }
}
















