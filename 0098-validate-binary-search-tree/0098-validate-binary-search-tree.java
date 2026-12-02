// class Solution { //wrong answer
//     public boolean isValidBST(TreeNode root) {
//         if(root==null) return true;
//       if(root.left!=null && root.left.val>=root.val) return false;
//       if(root.right!=null && root.right.val<=root.val) return false;  
//       return isValidBST(root.left) &&isValidBST(root.right);      
//     }
// }

class Solution { //correct answer
    public boolean isValidBST(TreeNode root) {
        if(root==null) return true;
        if(root.left==null && root.right== null) return true;
      if(root.val<=max(root.left)) return false;
      if(root.val>=min(root.right)) return false;  
      return isValidBST(root.left) && isValidBST(root.right);      
    }
    long max(TreeNode root)
    {
        if(root==null) return Long.MIN_VALUE;
        long a=root.val,b=max(root.left),c=max(root.right);
        return Math.max(a,Math.max(b,c));
    }
    long min(TreeNode root)
    {
        if(root==null) return Long.MAX_VALUE;
        long a=root.val,b=min(root.left),c=min(root.right);
        return Math.min(a,Math.min(b,c));
    }
}