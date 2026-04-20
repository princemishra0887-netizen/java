package collection.Basic;
import java.util.*;
public class leetcode_20 {
public static void main(String[] args) {
    
Stack <Character> stack = new Stack <>();
    String s = "{([])}";

    for(int i=0; i<s.length(); i++){
        char ch = s.charAt(i);
        if(ch == '(' || ch == '{' || ch == '['){
            stack.push(ch);
        }else{
            (stack.isEmpty()){
                System.out.print(false);
                return ;
            }
            char top = stack.pop();
            

        }
    }

}

}