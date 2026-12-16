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
    public boolean hasPathSum(TreeNode root, int targetSum) {

        if(root == null)
            return false;

      //Iterative approach
        // Stack<TreeNode> path = new Stack<>();
        // Stack<Integer> sumPath  = new Stack<>();

        // path.push(root);
        // sumPath.push(root.val);

        // while(!path.isEmpty()){
        //     TreeNode temp = path.pop();
        //     int sumVal = sumPath.pop();

        //     if(temp.left == null && temp.right == null && sumVal == targetSum)
        //         return true;

        //     if(temp.left!=null)  {
        //         path.push(temp.left);
        //         sumPath.push(temp.left.val + sumVal);
        //     }  
        //     if(temp.right!=null)  {
        //         path.push(temp.right);
        //         sumPath.push(temp.right.val + sumVal);
        //     }  
        // } 

        // return false;   

        //Recursive approach

        if(root.left == null && root.right == null && root.val == targetSum)
            return true;


        int remainingSum = targetSum - root.val;

        return hasPathSum(root.left, remainingSum) || hasPathSum(root.right, remainingSum);    
        
    }
}