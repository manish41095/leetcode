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
        Stack<TreeNode> stack = new Stack<>();
        TreeNode prev = null;
        TreeNode curr = root;
        while(curr!=null || !stack.isEmpty()){
            while(curr!=null){
                stack.push(curr);
                curr = curr.left;
            }

            curr = stack.pop();
            if(prev != null){
                if(curr.val <= prev.val)
                   return false;
            }
            prev = curr;
            curr = curr.right;
        }

        return true;
       // return validate(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    private boolean validate(TreeNode node, long min, long max) {
        // An empty subtree is always a valid BST
        if (node == null) {
            return true;
        }

        // Current node must stay strictly inside (min, max)
        if (node.val <= min || node.val >= max) {
            return false;
        }

        // Left child must be < node.val; right child must be > node.val
        return validate(node.left, min, node.val) 
            && validate(node.right, node.val, max);
    }
}