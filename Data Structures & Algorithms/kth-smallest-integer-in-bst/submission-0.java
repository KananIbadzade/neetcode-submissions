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
    public int kthSmallest(TreeNode root, int k) {
        List<Integer> list = new ArrayList<>();
        list = inorder(root, k, list);
        return list.get(k-1);
    }

    public List<Integer> inorder(TreeNode node, int k, List<Integer> list) {
        if (node == null) return list;
        inorder(node.left, k, list);
        list.add(node.val);
        inorder(node.right, k, list);


        return list;
    }
}
