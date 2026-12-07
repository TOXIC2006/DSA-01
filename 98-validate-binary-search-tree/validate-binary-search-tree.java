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
    public boolean isValidBST(TreeNode root) {
        ArrayList<Integer> st= new ArrayList<>();
         if( root.left==null && root.right==null){
             return true;
         }
        helper(root, st);
         for( int i=0;i<st.size()-1;i++){

             if( st.get(i+1)<=st.get(i)){
                 return false;
             } 
         }
        return true;

    }
      static  void helper(TreeNode root, ArrayList st){
         if( root==null){
             return;
         }
         helper( root.left,st);
         st.add(root.val);
         helper( root.right,st);
      }
}