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
    public static void nodesOfTrees(TreeNode p,List<String> list){
       
        if(p == null) {
            list.add("null");
            return;
        }

        list.add(String.valueOf(p.val));

        nodesOfTrees(p.left, list);
        nodesOfTrees(p.right, list);
      
    }
    public boolean isSameTree(TreeNode p, TreeNode q) {
           List<String> l1 = new ArrayList<>();
        List<String> l2 = new ArrayList<>();

        nodesOfTrees(p, l1);
        nodesOfTrees(q, l2);

        return l1.equals(l2);
    }
}