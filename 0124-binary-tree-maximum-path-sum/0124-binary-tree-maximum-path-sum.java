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
   
   int ans=Integer.MIN_VALUE;
   public int maxPath(TreeNode root){
    if(root==null){
        return 0;
    }
    int left=maxPath(root.left);
    int right=maxPath(root.right);
    left=Math.max(left,0);
    right=Math.max(right,0);
    ans=Math.max(ans,root.val+left+right);
    return root.val+Math.max(left,right);
   }
    public int maxPathSum(TreeNode root){
       ans=Integer.MIN_VALUE;
       maxPath(root);
       return ans;
    }
}