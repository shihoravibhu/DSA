// 654. Maximum Binary Tree

package BinaryTree;

public class bt24_constructMaximumBinaryTree {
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
    public TreeNode solve(int[] nums , int st , int en){

        if(st > en) return null;

        int i = 0 , maxi = st;

        for(i = st + 1 ; i<=en; i++){

            if(nums[maxi] < nums[i]){
               
                maxi = i;
            }
        }

        TreeNode root = new TreeNode(nums[maxi]);

        root.left = solve(nums , st , maxi - 1);
        root.right = solve(nums , maxi + 1 , en);

        return root;

    }
    public TreeNode constructMaximumBinaryTree(int[] nums) {
        
        if(nums == null) return null;

        return solve(nums,0,nums.length - 1);

    }
}
    public static void main(String[] args) {
        
    }
}
