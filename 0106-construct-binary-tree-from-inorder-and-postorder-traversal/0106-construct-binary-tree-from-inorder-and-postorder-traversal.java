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
    static int ind;
    static Map <Integer,Integer> map;
    public TreeNode buildTree(int[] inorder, int[] postorder) {
        ind=postorder.length-1;
        map=new HashMap<>();
        for(int i=0;i<inorder.length;i++){
            map.put(inorder[i],i);
        }
        return build(postorder,0,inorder.length-1);
    }
    public TreeNode build(int[] postorder,int start,int end){
        if(start>end){
            return null;
        }
        int rootV=postorder[ind--];
        TreeNode root=new TreeNode(rootV);
        int rootI=map.get(rootV);
        root.right=build(postorder,rootI+1,end);
        root.left=build(postorder,start,rootI-1);
        return root;
    }
}
