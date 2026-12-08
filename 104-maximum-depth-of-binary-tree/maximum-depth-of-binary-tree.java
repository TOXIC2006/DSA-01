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
    public int maxDepth(TreeNode root) {
        if(root==null){
            return 0;
        }
        int max[]= new int[1];
        helper(root,max);
        return max[0]+1;
    }
   static int helper( TreeNode root, int[] ma){
          if(root==null){
            return 0;
          }
          int left= helper(root.left,ma);
          int right= helper(root.right,ma);
          ma[0]=Math.max(ma[0],Math.max(left,right));

         return 1 + Math.max(left, right);
    }
}