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
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> path = new ArrayList<>();
        dfs(result,path,root,targetSum);
        return result;
    }
    private void dfs(List<List<Integer>> result, List<Integer> path, TreeNode root,int targetSum){
        if(root==null) return;

        path.add(root.val);
        targetSum-=root.val;

        if(root.left==null && root.right==null && targetSum==0){
            result.add(new ArrayList<>(path));
        }
        dfs(result,path,root.left,targetSum);
        dfs(result,path,root.right,targetSum);

        path.remove(path.size()-1);
    }
}