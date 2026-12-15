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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>>result=new ArrayList<>();
        if(root==null){
            return result;
        }
        Queue<TreeNode>q=new LinkedList<>();
        q.offer(root);
        int level=1;
        while(!q.isEmpty()){
            int sz=q.size();
            List<Integer>currentLevel=new ArrayList<>();
            for(int i=0;i<sz;i++){
                TreeNode node=q.poll();
                if(level%2==1){
                    currentLevel.add(node.val);
                }
                else{
                    currentLevel.add(0,node.val);
                }
                if(node.left!=null){
                    q.offer(node.left);
                }
                if(node.right!=null){
                    q.offer(node.right);
                }
            }
            result.add(currentLevel);
            level++;
        }
        return result;
    }
}