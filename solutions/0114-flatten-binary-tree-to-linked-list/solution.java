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
    LinkedList<TreeNode> ll = new LinkedList<>();

    public void dfs(TreeNode root) {
        if (root == null)
            return;

        if (!ll.isEmpty()) {
            ll.getLast().right = root;
        }

        ll.add(root);

        TreeNode left = root.left;
        TreeNode right = root.right;

        root.left = null;

        dfs(left);
        dfs(right);
    }

    public void flatten(TreeNode root) {
        dfs(root);
    }
}
