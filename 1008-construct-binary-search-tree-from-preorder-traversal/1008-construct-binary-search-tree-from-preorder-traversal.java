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
    static int i=0;
    public TreeNode bstFromPreorder(int[] preorder) {
        i=0;
        return construct(preorder,Long.MIN_VALUE,Long.MAX_VALUE);
    }
    public TreeNode construct (int []arr,long min,long max){
        if(i>=arr.length){
            return null;
        }
        int val=arr[i];
        if(val<=min || val>=max){
            return null;
        }
        TreeNode root=new TreeNode(val);
        i++;
        root.left=construct(arr,min,val);
        root.right=construct(arr,val,max);
        return root;
    }
}