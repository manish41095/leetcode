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
        List<Integer> result = new ArrayList<>();
       // dfs(root, 0, result); approach 1 recurisive

       if(root == null) return result ;
       Queue<TreeNode> queue = new LinkedList<>();

       queue.offer(root);
       while(!queue.isEmpty()){
        int levelSize = queue.size();
        int lastValue = 0;
        for(int i = 0 ; i < levelSize ; i++){
        TreeNode node = queue.poll();
        lastValue = node.val;

        if(node.left != null) queue.offer(node.left);
        if(node.right != null) queue.offer(node.right);
        
        }
        result.add(lastValue);

       }
        return result;
    }

    // private void dfs(TreeNode node, int depth, List<Integer> result) {
    //     if (node == null) {
    //         return;
    //     }

    //     // First time reaching this depth means this is the rightmost node
    //     if (depth == result.size()) {
    //         result.add(node.val);
    //     }

    //     // Traverse right child first, then left child
    //     dfs(node.right, depth + 1, result);
    //     dfs(node.left, depth + 1, result);
    // }
}