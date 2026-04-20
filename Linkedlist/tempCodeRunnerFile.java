 public class tempCodeRunnerFile {
public static class Node {
    int val;
    Node left;
    Node right; 

     Node(int val) {   
            this.val = val; 
}
}
public static void main(String[] args) {
    Node root = new Node(10);
    root.left = new Node(20);
    root.right = new Node(30);
    root.right.left = new Node(40);
    root.right.right = new Node(50);
    System.out.println(root.val);
    System.out.println(root.left.val);
    System.out.println(root.right.val);
    System.out.println(root.right.left.val);
    System.out.print(root.right.right.val);
}
 }


