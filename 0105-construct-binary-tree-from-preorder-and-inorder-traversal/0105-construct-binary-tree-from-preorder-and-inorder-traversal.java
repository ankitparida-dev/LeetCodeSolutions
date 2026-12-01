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
    static int ind=0;
    static Map<Integer,Integer> map;
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        ind=0;
        map=new HashMap<>();
        for(int i=0;i<inorder.length;i++){
            map.put(inorder[i],i);
        }
        return build(preorder,0,inorder.length-1);
    }
    public TreeNode build(int[] preorder,int start,int end){
        if(start>end){
            return null;
        }
        int rootV=preorder[ind++];
        TreeNode root=new TreeNode(rootV);
        int rootI=map.get(rootV);
        root.left=build(preorder,start,rootI-1);
        root.right=build(preorder,rootI+1,end);
        return root;
    }
}