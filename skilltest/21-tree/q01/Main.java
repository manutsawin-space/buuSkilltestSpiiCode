import java.util.Scanner;

public class Main {

    // -----------------------------------------------------------------
    // 1. Class Node (ให้นิสิตเติม isLeaf)
    // -----------------------------------------------------------------
    public static class Node {
        public Object data;
        public Node left = null;
        public Node right = null;
        public int height = 0;

        public Node(Object data) {
            this.data = data;
            this.height = 1;
        }

        public boolean isLeaf() {
            // TODO: คืนค่า true เมื่อโหนดนี้ไม่มีลูกทั้งซ้ายและขวา
            return left == null && right == null;
        }
    }

    // -----------------------------------------------------------------
    // 2. Class AVLTree (ส่วนที่นิสิตต้องเติม Logic ทั้งหมด)
    // -----------------------------------------------------------------
    public static class AVLTree {
        private Node root = null;

        // --- Helper Methods ---
        private int getHeight(Node node) {
            return (node == null) ? 0 : node.height;
        }

        private void updateHeight(Node node) {
            // TODO: อัปเดต node.height = 1 + max(ลูกซ้าย, ลูกขวา)
            node.height = 1 + Math.max(getHeight(node.left), getHeight(node.right));
        }

        private int getBalanceFactor(Node node) {
            // TODO: คืนค่า height(ซ้าย) - height(ขวา)
            return getHeight(node.left) - getHeight(node.right);
        }

        private Node rotateRight(Node y) {
            // TODO: เขียนการหมุนขวา (Right Rotation) และอัปเดต height
            Node x = y.left;
            Node middle = x.right;
            x.right = y;
            y.left = middle;
            updateHeight(y);
            updateHeight(x);
            return x;
        }

        private Node rotateLeft(Node x) {
            // TODO: เขียนการหมุนซ้าย (Left Rotation) และอัปเดต height
            Node y = x.right;
            Node middle = y.left;
            y.left = x;
            x.right = middle;
            updateHeight(x);
            updateHeight(y);
            return y;
        }

        private Node balance(Node node) {
            // TODO: ตรวจสอบ Balance Factor และทำการหมุน 4 กรณี (LL, LR, RR, RL)
            if (node == null) return null;
            updateHeight(node);
            int factor = getBalanceFactor(node);
            if (factor > 1) {
                if (getBalanceFactor(node.left) < 0) node.left = rotateLeft(node.left);
                return rotateRight(node);
            }
            if (factor < -1) {
                if (getBalanceFactor(node.right) > 0) node.right = rotateRight(node.right);
                return rotateLeft(node);
            }
            return node;
        }

        @SuppressWarnings("unchecked")
        private int compare(Object a, Object b) {
            return ((Comparable<Object>) a).compareTo(b);
        }

        // --- Mandatory Methods ตามสเปก ---

        public void insert(Object value) {
            // TODO: แทรกค่าแบบ BST จากนั้น updateHeight และ balance
            root = insert(root, value);
        }

        private Node insert(Node node, Object value) {
            if (node == null) return new Node(value);
            int result = compare(value, node.data);
            if (result < 0) node.left = insert(node.left, value);
            else if (result > 0) node.right = insert(node.right, value);
            else return node;
            return balance(node);
        }

        public void delete(Object value) {
            // TODO: ลบค่าออกจาก Tree จากนั้น updateHeight และ balance
            root = delete(root, value);
        }

        private Node delete(Node node, Object value) {
            if (node == null) return null;
            int result = compare(value, node.data);
            if (result < 0) node.left = delete(node.left, value);
            else if (result > 0) node.right = delete(node.right, value);
            else {
                if (node.left == null) return node.right;
                if (node.right == null) return node.left;
                Node successor = node.right;
                while (successor.left != null) successor = successor.left;
                node.data = successor.data;
                node.right = delete(node.right, successor.data);
            }
            return balance(node);
        }

        public boolean search(Object value) {
            // TODO: ค้นหาค่าใน Tree คืน true ถ้าพบ, false ถ้าไม่พบ
            Node node = root;
            while (node != null) {
                int result = compare(value, node.data);
                if (result == 0) return true;
                node = result < 0 ? node.left : node.right;
            }
            return false;
        }

        public void printPreOrder(Node leaf) {
            // TODO: ท่องโหนดแบบ Node -> Left -> Right
            if (leaf == null) return;
            System.out.print(leaf.data + " ");
            printPreOrder(leaf.left);
            printPreOrder(leaf.right);
        }

        public void printInOrder(Node leaf) {
            // TODO: ท่องโหนดแบบ Left -> Node -> Right
            if (leaf == null) return;
            printInOrder(leaf.left);
            System.out.print(leaf.data + " ");
            printInOrder(leaf.right);
        }

        public void printPostOrder(Node leaf) {
            // TODO: ท่องโหนดแบบ Left -> Right -> Node
            if (leaf == null) return;
            printPostOrder(leaf.left);
            printPostOrder(leaf.right);
            System.out.print(leaf.data + " ");
        }

        public boolean isFullBinaryTree(Node leaf) {
            // TODO: ตรวจสอบว่าทุกโหนดมีลูก 0 หรือ 2 ตัว
            if (leaf == null || leaf.isLeaf()) return true;
            if (leaf.left == null || leaf.right == null) return false;
            return isFullBinaryTree(leaf.left) && isFullBinaryTree(leaf.right);
        }

        public boolean isBalancedBinaryTree(Node leaf) {
            // TODO: ตรวจสอบว่าความสูงซ้าย-ขวาต่างกันไม่เกิน 1 ในทุกๆ โหนด
            return balancedHeight(leaf) >= 0;
        }

        private int balancedHeight(Node node) {
            if (node == null) return 0;
            int leftHeight = balancedHeight(node.left);
            int rightHeight = balancedHeight(node.right);
            if (leftHeight < 0 || rightHeight < 0 || Math.abs(leftHeight - rightHeight) > 1) return -1;
            return 1 + Math.max(leftHeight, rightHeight);
        }

        public void destroyTree(Node leaf) {
            // TODO: เคลียร์ค่า reference ในโหนดทั้งหมดให้เป็น null
            if (leaf == null) return;
            destroyTree(leaf.left);
            destroyTree(leaf.right);
            leaf.left = null;
            leaf.right = null;
            leaf.data = null;
            leaf.height = 0;
            if (leaf == root) root = null;
        }

        public Node getRoot() {
            return this.root;
        }
    }

    // -----------------------------------------------------------------
    // 3. Main Runner (ส่วนนี้แจกให้เพื่อใช้ตรวจ Input/Output กับ Grader)
    // -----------------------------------------------------------------
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AVLTree tree = new AVLTree();

        while (sc.hasNext()) {
            String cmd = sc.next();
            switch (cmd) {
                case "INSERT":
                    tree.insert(sc.nextInt());
                    break;
                case "DELETE":
                    tree.delete(sc.nextInt());
                    break;
                case "SEARCH":
                    System.out.println(tree.search(sc.nextInt()));
                    break;
                case "PREORDER":
                    tree.printPreOrder(tree.getRoot());
                    System.out.println();
                    break;
                case "INORDER":
                    tree.printInOrder(tree.getRoot());
                    System.out.println();
                    break;
                case "POSTORDER":
                    tree.printPostOrder(tree.getRoot());
                    System.out.println();
                    break;
                case "IS_FULL":
                    System.out.println(tree.isFullBinaryTree(tree.getRoot()));
                    break;
                case "IS_BALANCED":
                    System.out.println(tree.isBalancedBinaryTree(tree.getRoot()));
                    break;
                case "DESTROY":
                    tree.destroyTree(tree.getRoot());
                    break;
            }
        }
        sc.close();
    }
}
