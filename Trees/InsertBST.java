package Trees;

public class InsertBST {
    public static TreeNode insertIntoBST(TreeNode root, int val) {
        TreeNode newNode = new TreeNode(val);
         // Insert new node at empty position
        if(root == null) return newNode;

        // key already +nt do nothing
        if(val == root.val) return root;

        // insert left subtree
        if(val < root.val) 
           root.left = insertIntoBST(root.left ,val) ;

        // insert right subtree
        else 
           root.right = insertIntoBST(root.right ,val);

    return root;
    }
    public static void printInOrder(TreeNode root) {
        if (root == null) {
            return;
        }
        printInOrder(root.left);
        System.out.print(root.val + " ");
        printInOrder(root.right);
    }
    public static void main(String[] args) {
        TreeNode root = new TreeNode(4);
        root.left = new TreeNode(2);
        root.right = new TreeNode(7);
        root.left.left = new TreeNode(1);
        root.left.right = new TreeNode(3);

        int val = 5;
        TreeNode updatedRoot = insertIntoBST(root, val);

        printInOrder(updatedRoot);
    }

}
