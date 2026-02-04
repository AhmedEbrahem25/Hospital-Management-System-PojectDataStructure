package datastructures;

class BinarySearchTree {
    NodeBST root;

    public BinarySearchTree() {
        root = null;
    }

    // Insert a value into the BST
    public void insert(int value) {
        root = insertRec(root, value);
    }

    // Recursive function to insert a new value
    private NodeBST insertRec(NodeBST root, int value) {
        // If the tree is empty, create a new node
        if (root == null) {
            root = new NodeBST(value);
            return root;
        }

        // Otherwise, recur down the tree
        if (value < root.value) {
            root.left = insertRec(root.left, value);
        } else if (value > root.value) {
            root.right = insertRec(root.right, value);
        }

        // Return the (unchanged) node pointer
        return root;
    }

    // Inorder traversal (left-root-right)
    public void inorder() {
        inorderRec(root);
    }

    private void inorderRec(NodeBST root) {
        if (root != null) {
            inorderRec(root.left);
            System.out.print(root.value + " ");
            inorderRec(root.right);
        }
    }

    // Search a value in the BST
    public boolean search(int value) {
        return searchRec(root, value);
    }

    private boolean searchRec(NodeBST root, int value) {
        // Base cases: root is null or value is present at the root
        if (root == null) {
            return false;
        }
        if (root.value == value) {
            return true;
        }

        // Value is greater than root's value
        if (value > root.value) {
            return searchRec(root.right, value);
        }

        // Value is smaller than root's value
        return searchRec(root.left, value);
    }

    // Find the minimum value node in the BST
    public int minValue() {
        return minValueRec(root);
    }

    private int minValueRec(NodeBST root) {
        NodeBST current = root;
        while (current.left != null) {
            current = current.left;
        }
        return current.value;
    }

    // Find the maximum value node in the BST
    public int maxValue() {
        return maxValueRec(root);
    }

    private int maxValueRec(NodeBST root) {
        NodeBST current = root;
        while (current.right != null) {
            current = current.right;
        }
        return current.value;
    }

    // Delete a node from the BST
    public void delete(int value) {
        root = deleteRec(root, value);
    }

    private NodeBST deleteRec(NodeBST root, int value) {
        // Base case: If the tree is empty
        if (root == null) {
            return root;
        }

        // Otherwise, recur down the tree
        if (value < root.value) {
            root.left = deleteRec(root.left, value);
        } else if (value > root.value) {
            root.right = deleteRec(root.right, value);
        } else {
            // Node with only one child or no child
            if (root.left == null) {
                return root.right;
            } else if (root.right == null) {
                return root.left;
            }

            // Node with two children: Get the inorder successor
            root.value = minValueRec(root.right);

            // Delete the inorder successor
            root.right = deleteRec(root.right, root.value);
        }

        return root;
    }
}
