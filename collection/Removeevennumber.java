package collection;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Removeevennumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Integer> list = new ArrayList<>();

        for (int i = 0; i < 5; i++) {
            list.add(sc.nextInt());
        }

        System.out.print("Even Numbers : ");
        for (int i = 0; i < 5; i++) {
            if (list.get(i) % 2 == 0) {
                System.out.print(list.get(i) + " ");
            }
        }
    }
}

// int i=0;
// if(list.get(i)%2==0){
// System.out.println(list.get(i));
// }else{

// }System.out.println(list.get(i));
// }
// }
