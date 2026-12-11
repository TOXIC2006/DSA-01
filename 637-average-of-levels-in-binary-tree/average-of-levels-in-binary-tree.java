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
    public List<Double> averageOfLevels(TreeNode root) {
     Queue<TreeNode> que = new LinkedList<>();
      
      List<Double> ans= new ArrayList<>();
      if(root==null){
            return ans ;
        }
      que.offer(root);
      while(!que.isEmpty()){
         int size=que.size();
          int s=size;
         Double avg=0.0;
        while(size!=0){
            TreeNode node=que.remove();
            avg=avg+(double)node.val;
            if(node.left!=null){
                que.offer(node.left);
            }if(node.right!=null){
                 que.offer(node.right);
            }
            size--;
             
        }
        
        ans.add(avg/s);
      }
       return ans;
         
    }
}