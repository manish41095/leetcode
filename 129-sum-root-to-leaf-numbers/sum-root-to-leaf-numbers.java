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
    public int sumNumbers(TreeNode root) {
        //Iterative approach
        if(root == null)
            return 0;
        int totalSum = 0;    
        Stack<TreeNode> nodeStack = new Stack<>();
        Stack<Integer> sumStack = new Stack<>();

        nodeStack.push(root);
        sumStack.push(root.val);    

        while(!nodeStack.isEmpty()){
            TreeNode node = nodeStack.pop();
            int currSum = sumStack.pop();

            if(node.left == null && node.right == null)
                totalSum += currSum ;
           
            if(node.right!=null){
                nodeStack.push(node.right);
                sumStack.push(currSum*10 + node.right.val);
            }  

             if(node.left!=null){
                nodeStack.push(node.left);
                sumStack.push(currSum*10 + node.left.val);
            }  
        }
        return totalSum;

      // Recursive approach
      //  return dfs(root, 0);
    }

    public int dfs(TreeNode node, int currSum) {
        if (node == null)
            return 0;
        currSum = currSum * 10 + node.val;

        if (node.left == null && node.right == null)
            return currSum;
        return dfs(node.left, currSum) + dfs(node.right, currSum);
    }
}