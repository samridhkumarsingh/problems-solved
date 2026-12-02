// class Solution { //wrong answer
//     public boolean isValidBST(TreeNode root) {
//         if(root==null) return true;
//       if(root.left!=null && root.left.val>=root.val) return false;
//       if(root.right!=null && root.right.val<=root.val) return false;  
//       return isValidBST(root.left) &&isValidBST(root.right);      
//     }
// }

// class Solution { //bad correct answer
//     public boolean isValidBST(TreeNode root) {
//         if(root==null) return true;
//         // if(root.left==null && root.right== null) return true;
//       if(root.val<=max(root.left)) return false;
//       if(root.val>=min(root.right)) return false;  
//       return isValidBST(root.left) && isValidBST(root.right);      
//     }
//     long max(TreeNode root)
//     {
//         if(root==null) return Long.MIN_VALUE;
//         long a=root.val,b=max(root.left),c=max(root.right);
//         return Math.max(a,Math.max(b,c));
//     }
//     long min(TreeNode root)
//     {
//         if(root==null) return Long.MAX_VALUE;
//         long a=root.val,b=min(root.left),c=min(root.right);
//         return Math.min(a,Math.min(b,c));
//     }
// }

// class Solution { //good  answer method 2
//     public void inorder (TreeNode root,List<Integer>arr)
//     {
//         if(root==null) return;
//          inorder(root.left,arr);
//          arr.add(root.val);
//           inorder(root.right,arr);
//     }
//     public boolean isValidBST(TreeNode root) {
//         List<Integer> arr= new ArrayList<>();
//         inorder(root,arr);
//         for(int i=1;i<arr.size();i++)
//         {
//             if(arr.get(i)<=arr.get(i-1)) return false;
//         }
//         return true;
//     }

// }

class Solution { //method 3
    static boolean flag;
    public boolean isValidBST(TreeNode root) {
        flag=true;
       max(root);
       min(root);
       return flag;    
    }
    long max(TreeNode root)
    {
        if(root==null) return Long.MIN_VALUE;
        long leftMax=max(root.left);
        if(leftMax>=root.val) flag= false;
        long rightMax=max(root.right);
        return Math.max(root.val,Math.max(leftMax,rightMax));
    }
    long min(TreeNode root)
    {
        if(root==null) return Long.MAX_VALUE;
        long leftMin=min(root.left);
        long rightMin=min(root.right);
        if(rightMin<=root.val) flag=false;
        return Math.min(root.val,Math.min(leftMin,rightMin));
    }
}