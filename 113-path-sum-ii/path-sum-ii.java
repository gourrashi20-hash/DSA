
class Solution {
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> ans = new ArrayList<>();
        dfs(root, targetSum, new ArrayList<>(), ans);
        return ans;
    }

    private void dfs(TreeNode root, int remaining,
                     List<Integer> path,
                     List<List<Integer>> ans) {

        if (root == null) return;

        path.add(root.val);
        remaining -= root.val;

        if (root.left == null && root.right == null) {
            if (remaining == 0) {
                ans.add(new ArrayList<>(path));
            }
        } else {
            dfs(root.left, remaining, path, ans);
            dfs(root.right, remaining, path, ans);
        }

        path.remove(path.size() - 1);
    }
}
