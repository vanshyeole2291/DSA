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
    int maxsum = Integer.MIN_VALUE;
    public int maxPathSum(TreeNode root) {
        findMax(root);
        return maxsum;
    }
    private int findMax(TreeNode root){
        if(root==null) return 0;

        int l = Math.max(0,findMax(root.left));
        int r = Math.max(0,findMax(root.right));

        int curr = root.val+l+r;
        maxsum = Math.max(maxsum,curr);

        return root.val+Math.max(l,r);        
    }
}