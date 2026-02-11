package collection;

import java.util.*;

public class ReverseArray {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
    
          List<Integer> list = new ArrayList<>();
          for(int i=0; i<5; i++){
            list.add(sc.nextInt());
          }
           Collections.reverse(list);
    
    System.out.println(list);
}
}