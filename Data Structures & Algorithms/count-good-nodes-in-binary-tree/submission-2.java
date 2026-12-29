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

class NodeState {
    TreeNode node;
    int maxSoFar;

    NodeState(TreeNode node, int maxSoFar){
        this.node = node;
        this.maxSoFar = maxSoFar;
    }
}

class Solution {
    public int goodNodes(TreeNode root) {
        if(root == null) return 0;

        int count = 0;
        Deque<NodeState> stack = new ArrayDeque<>();
        stack.push(new NodeState(root, root.val));

        while(!stack.isEmpty()) {
            NodeState curr = stack.pop();
            TreeNode node = curr.node;
            int maxSoFar = curr.maxSoFar;

            if(node.val >= maxSoFar) {
                count++;
            }

            maxSoFar = Math.max(maxSoFar, node.val);

            if(node.left != null) {
                stack.push(new NodeState(node.left, maxSoFar));
            }

            if(node.right != null) {
                stack.push(new NodeState(node.right, maxSoFar));
            }
        }
        return count;
    }

}
