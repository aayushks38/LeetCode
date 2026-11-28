class Solution {
    public TreeNode increasingBST(TreeNode root) {
        if (root == null) {
            return null;
        }
        if (root.right == null && root.left == null) {
            return root;
        }
        root.right = increasingBST(root.right);
        TreeNode a = increasingBST(root.left);
        if (a == null) {
            return root;
        }
        TreeNode z = a;
        while (a.right != null) {
            a = a.right;
        }
        a.right = root;
        root.left = null;
        return z;
    }
}