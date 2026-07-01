// 538. Convert BST to Greater Tree

package BST;

public class b15_convertBST {
    /**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {

    private int sum = 0;

    public TreeNode convertBST(TreeNode root){
        
        if(root == null) return root;        

        convertBST(root.right);   // Traverse right subtree first (larger values)

        sum += root.val;        // Update sum and current node
        root.val = sum;

        convertBST(root.left);      // Traverse left subtree

        return root;
        
    }
}
    public static void main(String[] args) {
        
    }
}
