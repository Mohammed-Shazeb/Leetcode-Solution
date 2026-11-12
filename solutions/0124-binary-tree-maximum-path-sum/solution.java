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
    // int res = Integer.MIN_VALUE;
    private int maxSum;
    
    public int helper(TreeNode root) {
        if(root == null) return 0;

        int left = helper(root.left); // take 0 when function returns -ve no.
        int right = helper(root.right);

        int neecheHiMilgayaAnswer = left + right + root.val; // (1)
        int koiEkAcha = Math.max(left, right) + root.val; // (2)
        int onlyRootAcha = root.val; // (3)

        maxSum = Math.max(maxSum, Math.max(neecheHiMilgayaAnswer, Math.max(koiEkAcha, onlyRootAcha)));
        
        // Most important part
        return Math.max(koiEkAcha, onlyRootAcha);
    }
    public int maxPathSum(TreeNode root) {
        maxSum = Integer.MIN_VALUE;
        helper(root);
        return maxSum;
    }
}
