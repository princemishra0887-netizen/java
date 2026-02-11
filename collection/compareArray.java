package collection;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class compareArray {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        List <Integer> list=new ArrayList<>();
           List <Integer> list2=new ArrayList<>();
          
        for(int i=0; i<5; i++){
            list.add(sc.nextInt());
        }
          for(int i=0; i<5; i++){
            list2.add(sc.nextInt());
        }
        if(list.equals(list2)){
        System.out.println("equal");
} else{
    System.out.println("not equal");
}
}
}