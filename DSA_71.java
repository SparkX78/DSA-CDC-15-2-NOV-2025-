public class DSA_71 {
    static class TreeNode{
        int val;
        TreeNode left, right;

        TreeNode(int val){
            this.val = val;
        }

        TreeNode(int val, TreeNode left, TreeNode right){
            this.val =val;
            this.left = left;
            this.right = right;

        }
    }
    public static boolean binary_Search(TreeNode root){
        return is_validate(root, null, null);
    }
    private static boolean is_validate(TreeNode node, Integer low, Integer high){
        if(node == null){
            return true;
        }
        if((low != null && node.val <= low) || (high != null && node.val >= high)){
            return false;
        }
        return is_validate(node.left, low, node.val)&& is_validate(node.right, node.val, high);
    }

    public static void main(String args[]){
        TreeNode tree = new TreeNode(21);
        tree.left = new TreeNode(18);
        tree.left.left = new TreeNode(16);
        tree.left.left.right = new TreeNode(20);
        tree.right = new TreeNode(24);

        System.out.println(binary_Search(tree));
    }
}
