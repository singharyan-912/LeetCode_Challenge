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
    void postorder(TreeNode root, int targetSum, List<List<Integer>> ans, List<Integer> curr) {
        if (root == null) {
            return;
        }

        curr.add(root.val);
        targetSum -= root.val;

        if (root.left == null && root.right == null && targetSum == 0) {
            ans.add(new ArrayList<>(curr));
        }

        postorder(root.left, targetSum, ans, curr);
        postorder(root.right, targetSum, ans, curr);

        curr.remove(curr.size() - 1);
    }

    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();
        postorder(root, targetSum, ans, curr);
        return ans;
    }
}
