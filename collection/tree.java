import java.util.LinkedList;
import java.util.Queue;

public class TreeNode {
      int val;
     TreeNode left;
      TreeNode right;
      TreeNode() {}
      TreeNode(int val) { this.val = val; }
      TreeNode(int val, TreeNode left, TreeNode right) {
          this.val = val;
          this.left = left;
          this.right = right;
      }
  }


public class tree {

    public static int rob(TreeNode root){
        if (root == null) {
            return 0;
        }

        Queue <TreeNode> q = new LinkedList<>();
        q.add(root);

        int amount = 0;

        while (!q.isEmpty()) {

            int sum = 0;
            TreeNode currNode  = q.remove();
            if (currNode == null) {
                if (q.isEmpty()) {
                    break;
                }else{
                    q.add(null);
                }
            }else{

                sum+=currNode.val;
                if (currNode.left!=null) {
                    q.add(currNode.left);
                }
                if (currNode.right!=null) {
                    q.add(currNode.right);
                }
            }
            amount = Math.max(amount, sum);
        }
        return amount;

    }

    public static void main(String[] args) {
        
    }
}
