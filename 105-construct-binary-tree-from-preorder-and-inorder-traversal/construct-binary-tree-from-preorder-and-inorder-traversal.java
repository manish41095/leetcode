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
    private int preorderIndex = 0;
    private Map<Integer, Integer> inorderIndexMap = new HashMap<>();
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        for(int i = 0 ; i < inorder.length ; i++)
            inorderIndexMap.put(inorder[i],i);
        return buildSubTree(preorder, 0 , inorder.length - 1);    
    }

    public TreeNode buildSubTree(int[] preorder, int left , int right){
        if(left > right) //Base case: no elements left to construct the subtree
            return null;

        // Pick the current root from preorder and advance the pointer
        int rootValue = preorder[preorderIndex++];
        TreeNode root = new TreeNode(rootValue);

        // Find where this root splits the inorder array
        int inorderIndex = inorderIndexMap.get(rootValue);

        // IMPORTANT: Build the left subtree BEFORE the right subtree
        // because preorder visits Root -> Left -> Right
        root.left = buildSubTree(preorder, left , inorderIndex - 1);
        root.right = buildSubTree(preorder, inorderIndex + 1 , right);

        return root;    
    }
}