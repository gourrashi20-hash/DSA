/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
//     public static boolean getPath(TreeNode root,TreeNode p,ArrayList<TreeNode> path){
//         if(root==null){
//             return false;
//         }
//         path.add(root);
//         if(root==p){
//             return true;
//         }
//        if(getPath(root.left,p,path)) {
//     return true;
// }

// if(getPath(root.right,p,path)) {
//     return true;
// }
    
//     path.remove(path.size()-1);
//     return false;
//     }
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
    //     ArrayList<TreeNode> path1=new ArrayList<>();
    //      ArrayList<TreeNode> path2=new ArrayList<>();
    //      getPath(root,p,path1);
    //        getPath(root,q,path2);
    //        int i=0;
    //        for(;i<path1.size()&&i<path2.size();i++){
    //         if(path1.get(i)!=path2.get(i)){
    //             break;
    //         }
    //        }
    //        TreeNode lca=path1.get(i-1);
    // return lca;
     if(root == null || root == p || root == q) {
            return root;
        }
 if(p.left == q || p.right == q) return p;
        if(q.left == p || q.right == p) return q;
        TreeNode left = lowestCommonAncestor(root.left, p, q);
        TreeNode right = lowestCommonAncestor(root.right, p, q);

        if(left != null && right != null) {
            return root;
        }

        if(left != null) {
            return left;
        }

        return right;
    }
}