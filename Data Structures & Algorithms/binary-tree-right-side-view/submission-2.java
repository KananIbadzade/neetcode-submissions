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
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> list = new ArrayList<>();
        Queue<TreeNode> que = new ArrayDeque<>();
        if (root == null) return list;
        que.offer(root);

        while(!que.isEmpty()) {
            int n = que.size();
            for (int i=0; i<n; i++) {
                TreeNode node = que.poll();

                if (i == n-1) list.add(node.val);
                

                if (node.left != null) que.offer(node.left);
                if (node.right != null) que.offer(node.right);
            }
        }
        
        return list;
    }
}
