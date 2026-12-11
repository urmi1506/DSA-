package Trees;

public class DeleteBST {

    public static TreeNode deleteNode(TreeNode root, int key) {
        if (root == null) {
            return null;
        }
        // Search for the node
        if (key < root.val) {
            root.left = deleteNode(root.left, key);
        }
        else if (key > root.val) {
            root.right = deleteNode(root.right, key);
        }
        else {
            // Case 1: No left child
            if (root.left == null) {
                return root.right;
            }
            // Case 2: No right child
            if (root.right == null) {
                return root.left;
            }
            // Case 3: Both children exist
            TreeNode successor = root.right;

            while (successor.left != null) {
                successor = successor.left;
            }
            root.val = successor.val;
            root.right = deleteNode(root.right, successor.val);
        }
        return root;
    }
    private static void printInOrder(TreeNode root) {
        if (root != null) {
            printInOrder(root.left);
            System.out.print(root.val + " ");
            printInOrder(root.right);
        }
    }
    public static void main(String[] args) {
        TreeNode root = new TreeNode(5);
        root.left = new TreeNode(3);
        root.right = new TreeNode(6);
        root.left.left = new TreeNode(2);
        root.left.right = new TreeNode(4);
        root.right.right = new TreeNode(7);

        int key = 3;
        TreeNode updatedRoot = deleteNode(root, key);
        System.out.println("Updated BST after deleting " + key + ":");
        printInOrder(updatedRoot);
    }
}