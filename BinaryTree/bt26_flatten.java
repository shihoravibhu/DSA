// 114. Flatten Binary Tree to Linked List

package BinaryTree;

public class bt26_flatten {
     // public void helper(TreeNode root, List<TreeNode> list) {
    //     if (root == null) return;
    //     list.add(root);
    //     helper(root.left, list);
    //     helper(root.right, list);
    // }

    private TreeNode nextRight = null;

    public void flatten(TreeNode root) {
        // if (root == null) return;

        // List<TreeNode> list = new ArrayList<>();
        // helper(root, list);

        // // Reconstruct tree as a linked list
        // for (int i = 0; i < list.size() - 1; i++) {
        //     TreeNode curr = list.get(i);
        //     TreeNode next = list.get(i + 1);
        //     curr.left = null;
        //     curr.right = next;
        // }


        // or (Optimize)

        // apde ahiya reverse preorder lesi 
        // etle k pela right and then left then root

        if(root == null) return;

        flatten(root.right);
        flatten(root.left);

        root.left = null;
        root.right = nextRight;
        nextRight = root;           // nextRight ne update 

    }
    public static void main(String[] args) {
        
    }
}
