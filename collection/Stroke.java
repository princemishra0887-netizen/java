package collection;
import java.util.*;
import java.util.Scanner;
public class Stroke {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        String s1 = "Hello World";

        for(int i=s1.length()-1 ; i>=0; i--){
            char ch = s1.charAt(i);
        
        System.out.print(ch);
    }
}
}
