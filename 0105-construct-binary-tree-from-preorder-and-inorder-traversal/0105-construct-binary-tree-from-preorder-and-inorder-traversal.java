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
 */class Solution {

    public TreeNode buildTree(int[] preorder, int[] inorder) {

        return construct(preorder, inorder, 0, 0, inorder.length - 1);
    }

    public TreeNode construct(int[] preorder, int[] inorder,
                              int preStart, int inStart, int inEnd) {

        // Base condition
        if (inStart > inEnd) {
            return null;
        }

        // Preorder se root
        int rootValue = preorder[preStart];

        TreeNode root = new TreeNode(rootValue);

        // Inorder mein root ka index find karo
        int rootIndex = inStart;

        while (inorder[rootIndex] != rootValue) {
            rootIndex++;
        }

        // Left subtree ka size
        int leftSize = rootIndex - inStart;

        // Left subtree construct karo
        root.left = construct(preorder, inorder,
                              preStart + 1,
                              inStart,
                              rootIndex - 1);

        // Right subtree construct karo
        root.right = construct(preorder, inorder,
                               preStart + leftSize + 1,
                               rootIndex + 1,
                               inEnd);

        return root;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna