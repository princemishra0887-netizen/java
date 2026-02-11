import java.util.*;
public class Arraytolist {
    public static void main(String[] args) {
        int a[] ={23,67,86,56};
        List <Integer> list =new ArrayList <>(Arrays.stream(a).boxed().toList());
        List <Integer> list2 =new ArrayList <>();

        list2.add(22);
        list2.add(67);
        list2.add(56);
        list2.add(13);

        System.out.println(list.contains(3));
        // System.out.println(list);
        list.retainAll(list2);
      
        System.out.println("Coommon Element" + list);

          list.removeAll(list2);
          System.out.println("Diffrence element" + list2);
            }
}
