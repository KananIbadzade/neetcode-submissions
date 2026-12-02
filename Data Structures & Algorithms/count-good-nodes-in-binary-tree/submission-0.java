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
    // if node > root that path does not have good nodes
    // root < node to be good 
    // root < any node in the way from root to nodes should be < node
    // not a valid binary tree
    // has dublicate node.val, and negative node.val
    //DFS
    public int goodNodes(TreeNode root) {
        return dfs(root, root.val);
    }

    public int dfs(TreeNode root, int max) {
        if (root == null) return 0;

        int count =0;
        if (root.val>= max) {
            count = 1;
            max = root.val;
        }

        return count + dfs(root.left, max) + dfs(root.right, max);
    }
}
