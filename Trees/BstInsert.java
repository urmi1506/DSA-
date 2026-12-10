package Trees;

public class BstInsert {
    public static TreeNode insertIntoBST(TreeNode root, int val) {
        TreeNode newNode = new TreeNode(val);
         // Insert new node at empty position
        if(root == null) return newNode;

        TreeNode curr = root;
        TreeNode parent = null;

        while(curr != null){
            // store real node 
            parent = curr;

            // duplicate key
            if(val == curr.val) return root;

            // left subtree
            if(val < curr.val) 
               curr =curr.left;
            
            // right subtree
            else
                curr = curr.right;
        }
        // add new node to parent node
        if(val < parent.val) parent.left = newNode;
        else parent.right = newNode;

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
