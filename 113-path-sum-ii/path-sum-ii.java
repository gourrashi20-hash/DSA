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
    public static void helper(TreeNode root, int targetSum,List<List<Integer>> list,List<Integer> list1){
    if(root==null){
        return;
    }
     list1.add(root.val);
    if(root.left==null && root.right==null){
        if(root.val==targetSum){
            list.add(new ArrayList<>(list1));
        }
        list1.remove(list1.size() - 1);
        return;
    }
    helper(root.left, targetSum-root.val,list,list1);
    helper(root.right, targetSum-root.val,list,list1);
    list1.remove(list1.size() - 1);

    }
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
     List<List<Integer>> list = new ArrayList<>();
    List<Integer> list1 = new ArrayList<>();

    helper(root, targetSum, list, list1);

    return list;
    }
}