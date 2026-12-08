class Solution {
    public int minDepth(TreeNode root) {
        if (root == null) {
            return 0;
        }
        return helper(root);
    }

    static int helper(TreeNode root) {
        if (root == null) {
            return 0;
        }
        int left = helper(root.left);
        int right = helper(root.right);

        if (root.left == null || root.right == null) {
            return 1 + Math.max(left, right);
        }
        return 1 + Math.min(left, right);
    }
}