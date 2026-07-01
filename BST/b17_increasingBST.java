// 897. Increasing Order Search Tree

package BST;

public class b17_increasingBST {
    private TreeNode helper(TreeNode root, TreeNode next){     
         //straight forword idea is 
        //  result = inorder(root.left) + root + inorder(root.right)

        if(root == null) return next;

        TreeNode res = helper(root.left,root);
        root.left = null;
        root.right = helper(root.right,next);

        return res;

    }
    public TreeNode increasingBST(TreeNode root) {
        return helper(root,null);
    }
    public static void main(String[] args) {
        
    }
}
