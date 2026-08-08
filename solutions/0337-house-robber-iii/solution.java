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
    public int rob(TreeNode root) {
        int[] result = dfs(root);
        return Math.max(result[0], result[1]);
    }

    private int[] dfs(TreeNode root) {
        // Base case: an empty house yields $0
        if (root == null) {
            return new int[] { 0, 0 };
        }

        // Recurse down to left and right children
        int[] left = dfs(root.left);
        int[] right = dfs(root.right);

        int[] current = new int[2];

        // we are robbing the curr node and not taking the adj node
        current[0] = root.val + left[1] + right[1];

        // Not robbing the curr node taking its children node
        current[1] = Math.max(left[0], left[1]) + Math.max(right[0], right[1]);

        

        return current;
    }

}
