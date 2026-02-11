package collection;
import java.util.*;




import java.util.*; 

public class Robotic {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s= sc.nextLine();
        int x=0;
        int y=0;

        for(char c : s.toCharArray()) {
           if (c=='U') y++;
           else if(c=='D') y--;
           else if(c=='L') x--;
           else if(c=='R') x++;
             
            
           }
           System.out.println(x + " " + y);
            }
        }
        // Ques... 1
        // int n = sc.nextInt();
        // if (n % 2 == 0) {
        //     System.out.println("even");
        // } else {
        //     System.out.println("odd");
        // }

        // Ques... 2
        // int n = sc.nextInt();
        // if (n % 2 != 0) {
        //     System.out.println("odd");
        // } else {
        //     System.out.println("even");
        // }

        // Ques... 3
        // int n = sc.nextInt();
        // n /= 10;
        // n %= 10;
        // System.out.println("last digit: " + n);
  