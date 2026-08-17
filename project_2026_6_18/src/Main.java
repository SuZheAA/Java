public class Main {
    public static void main(String[] args) {
        BinaryTree bt = new BinaryTree();
        BinaryTree.TreeNode root = bt.createTree();

        bt.preOrder(root);
        System.out.println();

        bt.inOrder(root);
        System.out.println();

        bt.postOrder(root);
        System.out.println();
    }
}