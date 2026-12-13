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
    List<Integer> res;
    public List<Integer> rightSideView(TreeNode root) {

        res = new ArrayList<>();
        int[] maxDepth = new int[]{-1};

        dfs(root,0,maxDepth);
        return res;
    }
    public void dfs(TreeNode node, int depth, int[] maxDepth){

        if(node == null) return;
        if(depth > maxDepth[0]){
            res.add(node.val);
            maxDepth[0] = depth;
        }
        dfs(node.right,depth + 1, maxDepth);
        dfs(node.left,depth + 1, maxDepth);


    }
}
