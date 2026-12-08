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
    public int maxPathSum(TreeNode root) {
         int max[]= new int[1];
         max[0]=Integer.MIN_VALUE;
         helper(root,max);
         return max[0];
    }
    static int helper(TreeNode root, int [] max){
          if(root==null){
            return 0;
          }
        int leftsum = Math.max(0, helper(root.left, max));
        int rightsum = Math.max(0, helper(root.right, max));
        int sum = root.val + leftsum + rightsum;
        max[0] = Math.max(sum, max[0]);
          return root.val + Math.max(leftsum, rightsum);
    }
}