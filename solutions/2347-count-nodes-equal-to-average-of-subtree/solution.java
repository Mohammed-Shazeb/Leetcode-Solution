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
    int res = 0;

    public int[] helper(TreeNode root) {

        if (root == null) {
            return new int[]{0, 0};
        }

        int[] left = helper(root.left);
        int leftSum = left[0];
        int leftNodes = left[1];

        int[] right = helper(root.right);
        int rightSum = right[0];
        int rightNodes = right[1];

        int sum = root.val + leftSum + rightSum;
        int nodes = 1 + leftNodes + rightNodes;

        int average = sum / nodes;

        if (average == root.val) {
            res++;
        }

        return new int[]{sum, nodes};
    }

    public int averageOfSubtree(TreeNode root) {
        helper(root);
        return res;
    }
}
