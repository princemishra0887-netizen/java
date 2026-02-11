import java.util.*;
public class copyArray{
    public static void main(String[]args){
     Scanner sc=new Scanner(System.in);
     List<Integer> list1 = new ArrayList<>();

     for(int i=0; i<7; i++){
        list1.add(sc.nextInt());
     }
     List<Integer> list2 = new ArrayList<>(list1);
      System.out.println(list2);
     
         }
}
         
