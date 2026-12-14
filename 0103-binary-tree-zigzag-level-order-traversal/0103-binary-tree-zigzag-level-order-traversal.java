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
        List<List<Integer>> list = new ArrayList<>();
        if(root==null) return list;

        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);
        boolean d =false;

        while(!q.isEmpty()){
            LinkedList<Integer> l = new LinkedList<>();
            int s =q.size();
            
            for(int i=0;i<s;i++){
                TreeNode curr = q.poll();
                
                if(d){
                    l.addFirst(curr.val);
                }else{
                    l.add(curr.val);
                }

                if(curr.left!=null){
                    q.offer(curr.left);
                }
                if(curr.right!=null){
                    q.offer(curr.right);
                }
            }
            list.add(l);
            d=!d;
        }
        return list;
    }
}