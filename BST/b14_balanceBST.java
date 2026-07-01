// 1382. Balance a Binary Search Tree

package BST;

import java.util.ArrayList;
import java.util.List;

public class b14_balanceBST {
  
    public void traverse(TreeNode root ,List<Integer> list){

        if(root == null){
            return;
        }

        traverse(root.left,list);
        list.add(root.val);
        traverse(root.right,list);
    }
    public List<Integer> inorderTraversal(TreeNode root) {

        List<Integer> list = new ArrayList<>();

        traverse(root,list);

        return list;
        
    }

    // private int i = 0; 

    public TreeNode constructBST(List<Integer> list,int left , int right){

      if(left > right){
        return null;
      }

      int mid = left + (right - left)/2;

      TreeNode root = new TreeNode(list.get(mid));

      root.left = constructBST(list,left,mid-1);
      root.right = constructBST(list,mid+1,right);

      return root;
     
    } 
    
    public TreeNode balanceBST(TreeNode root) {        
        
        List<Integer> list = inorderTraversal(root);

        return constructBST(list,0,list.size()-1);

        // or
        
        // return constructBST(inorderTraversal(root),0,inorderTraversal(root).size() - 1);
    }

    public static void main(String[] args) {
        
    }
}
