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
         Deque<TreeNode> stack = new ArrayDeque<>();
        TreeNode current = root;
        
        while (current != null || !stack.isEmpty()) {
            // 1. Go as far left as possible to find the smallest unvisited node
            while (current != null) {
                stack.push(current);
                current = current.left;
            }
            
            // 2. Process the next smallest node
            current = stack.pop();
            k--;
            
            // 3. If we have popped k nodes, this is our answer
            if (k == 0) {
                return current.val;
            }
            
            // 4. Move to the right subtree to find the next larger values
            current = current.right;
        }
        
        return -1;
    }
}