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
    public static void helper(TreeNode root,List<String> paths,String path){
        if(root==null){
            return;
        }
        path+=root.val;
        if(root.left==null && root.right==null){
           paths.add(path);
            return;
        }
        path+="->";
         helper(root.left,paths,path);
           helper(root.right,paths,path);
        
      
    }
    public List<String> binaryTreePaths(TreeNode root) {
        List<String> list=new ArrayList<>();
        String str="";
        helper(root,list,str);
        return list;
    }
}