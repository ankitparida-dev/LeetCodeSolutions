class Solution {
    int max = 0;

    public int longestUnivaluePath(TreeNode root) {
        solve(root);
        return max;
    }

    public int solve(TreeNode root) {
        if(root == null) {
            return 0;
        }

        int left = solve(root.left);
        int right = solve(root.right);

        if(root.left != null && root.left.val == root.val) {
            left++;
        } else {
            left = 0;
        }

        if(root.right != null && root.right.val == root.val) {
            right++;
        } else {
            right = 0;
        }

        max = Math.max(max, left + right);

        return Math.max(left, right);
    }
}