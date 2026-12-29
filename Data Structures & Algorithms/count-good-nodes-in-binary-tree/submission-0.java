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
    public int goodNodes(TreeNode root) {
        if(root == null) return 0;
        int maxSoFar = root.val;
        int left = dfs(root.left, maxSoFar);
        int right = dfs(root.right, maxSoFar);
        return 1 + left + right;
    }

    private int dfs(TreeNode root, int maxSoFar) {
        if(root == null) return 0;
        int count = 0;
        if(root.val >= maxSoFar) {
            count = 1;
        }

        maxSoFar = Math.max(maxSoFar, root.val);

        int left = dfs(root.left, maxSoFar);
        int right = dfs(root.right, maxSoFar);
        return count + left + right;
    }
}
