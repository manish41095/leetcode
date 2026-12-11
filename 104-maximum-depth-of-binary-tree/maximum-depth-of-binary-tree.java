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
    public int maxDepth(TreeNode root) {
        if(root == null)
            return 0;

        int left = maxDepth(root.left);
        int right = maxDepth(root.right);
        
        return 1 + Math.max(left,right);

        // Queue<TreeNode> queue = new LinkedList<>();
        // int depth = 0;

        // if (root == null)
        //     return 0;

        // queue.add(root);

        // while (true) {
        //     int childCount = queue.size();
        //     if (childCount == 0)
        //         return depth;
        //     while (childCount > 0) {
        //         TreeNode node = queue.poll();

        //         if (node.left != null)
        //             queue.add(node.left);
        //         if (node.right != null)
        //             queue.add(node.right);
        //         childCount--;

        //     }
        //     depth++;
        // }
     
    }
}