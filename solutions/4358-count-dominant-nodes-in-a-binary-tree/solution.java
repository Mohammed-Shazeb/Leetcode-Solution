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
    int count = 0;
     private int helper(TreeNode node) {
        if (node == null) {
            return Integer.MIN_VALUE;
        }

        int leftMax = helper(node.left);
        int rightMax = helper(node.right);

        if (node.val >= Math.max(leftMax, rightMax)) {
            count++;
        }

        return Math.max(node.val, Math.max(leftMax, rightMax));
    }
    public int countDominantNodes(TreeNode root) {
        count = 0;
        helper(root);
        return count;
        
    }
}
