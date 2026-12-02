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
    public boolean isValidBST(TreeNode root) {
        return validate(root, null, null);
    }
    
    private boolean validate(TreeNode node, Integer min, Integer max) {
        // Base case: empty tree is valid
        if (node == null) return true;
        
        // Check if current node violates min/max constraint
        if (min != null && node.val <= min) return false;
        if (max != null && node.val >= max) return false;
        
        // For left subtree: max becomes current node's value
        // For right subtree: min becomes current node's value
        return validate(node.left, min, node.val) 
            && validate(node.right, node.val, max);
    }
}

