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
    public TreeNode bstFromPreorder(int[] preorder) {
        if(preorder.length == 0){
            return null;
        }

        TreeNode root = new TreeNode(preorder[0]);

        int i=1;

        while(i<preorder.length && preorder[i]<root.val){
            i++;
        }

        int left[] = Arrays.copyOfRange(preorder,1,i);
        int right[] = Arrays.copyOfRange(preorder,i,preorder.length);

        root.left = bstFromPreorder(left);
        root.right = bstFromPreorder(right);

        return root;
    }
}