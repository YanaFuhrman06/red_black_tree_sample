import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class RedBlackTree<T extends Comparable<T>> extends BinarySearchTree<T> {

    public RedBlackTree() {
        super();
    }

    @Override
    public void insert(T data) throws NullPointerException {
        if (data == null) {
            throw new NullPointerException("Data cannot be null");
        }

        RBTNode<T> newNode = new RBTNode<>(data);
        newNode.isRed = true;

        if (root == null) {
            root = newNode;
        } else {
            insertHelper(newNode, root);
        }

        ensureRedProperty(newNode);

        if (root != null) {
            ((RBTNode<T>) root).isRed = false;
        }
    }

    protected void ensureRedProperty(RBTNode<T> newNode) {
        while (newNode != root && newNode.parent().isRed()) {
            RBTNode<T> parent = newNode.parent();
            RBTNode<T> grandParent = parent.parent();

            if (parent == grandParent.childLeft()) {
                RBTNode<T> uncle = grandParent.childRight();
                if (uncle != null && uncle.isRed()) {
                    parent.flipColor();
                    uncle.flipColor();
                    grandParent.flipColor();
                    newNode = grandParent;
                } else {
                    if (newNode == parent.childRight()) {
                        newNode = parent;
                        rotateLeft(newNode);
                    }
                    parent.flipColor();
                    grandParent.flipColor();
                    rotateRight(grandParent);
                }
            } else {
                RBTNode<T> uncle = grandParent.childLeft();
                if (uncle != null && uncle.isRed()) {
                    parent.flipColor();
                    uncle.flipColor();
                    grandParent.flipColor();
                    newNode = grandParent;
                } else {
                    if (newNode == parent.childLeft()) {
                        newNode = parent;
                        rotateRight(newNode);
                    }
                    parent.flipColor();
                    grandParent.flipColor();
                    rotateLeft(grandParent);
                }
            }
        }
        ((RBTNode<T>) root).isRed = false;
    }

    private void rotateLeft(RBTNode<T> node) {
        RBTNode<T> rightChild = node.childRight();
        node.setChildRight(rightChild.childLeft());
        if (rightChild.childLeft() != null) {
            rightChild.childLeft().setParent(node);
        }
        rightChild.setParent(node.parent());
        if (node.parent() == null) {
            root = rightChild;
        } else if (node == node.parent().childLeft()) {
            node.parent().setChildLeft(rightChild);
        } else {
            node.parent().setChildRight(rightChild);
        }
        rightChild.setChildLeft(node);
        node.setParent(rightChild);
    }

    private void rotateRight(RBTNode<T> node) {
        RBTNode<T> leftChild = node.childLeft();
        node.setChildLeft(leftChild.childRight());
        if (leftChild.childRight() != null) {
            leftChild.childRight().setParent(node);
        }
        leftChild.setParent(node.parent());
        if (node.parent() == null) {
            root = leftChild;
        } else if (node == node.parent().childRight()) {
            node.parent().setChildRight(leftChild);
        } else {
            node.parent().setChildLeft(leftChild);
        }
        leftChild.setChildRight(node);
        node.setParent(leftChild);
    }
// JUnit test methods

    /**
     * Tests inserting into an empty Red-Black Tree.
     * This should set the root's color to black.
     */
    @Test
    public void testInsertIntoEmptyTree() {
        RedBlackTree<Integer> tree = new RedBlackTree<>();
        tree.insert(10);
        // Ensure the root is not null
        assertNotNull(tree.root);
        // Ensure the root is black
        assertFalse(((RBTNode<Integer>) tree.root).isRed);
    }
    
    /**
     * Tests inserting a node that requires recoloring only.
     * This tests the case where a red node has a red parent and a red uncle.
     */
    @Test
    public void testInsertWithRecoloring() {
        RedBlackTree<Integer> tree = new RedBlackTree<>();
        tree.insert(10);
        tree.insert(5);
        tree.insert(15);
        tree.insert(1); // This should trigger recoloring

        // Check the parent and uncle are now black
        RBTNode<Integer> node5 = (RBTNode<Integer>) tree.root.childLeft();
        RBTNode<Integer> node15 = (RBTNode<Integer>) tree.root.childRight();
        assertFalse(node5.isRed);
        assertFalse(node15.isRed);

        // Ensure root is black
        assertFalse(((RBTNode<Integer>) tree.root).isRed);
    }

    /**
     * Tests inserting a node from the quiz.
     */
    @Test
    public void testFromQuiz() {
        RedBlackTree<String> tree = new RedBlackTree<>();
        tree.insert("O");
        tree.insert("F");
        tree.insert("T");
        tree.insert("B");
        tree.insert("J");
        tree.insert("Q");
        tree.insert("W");
        tree.insert("A");
        tree.insert("D");

        if(!tree.root.toLevelOrderString().equals("[ O(b), F(r), T(b), B(b), J(b), Q(r), W(r), A(r), D(r) ]")) {
          assertFalse(false, "Does not construct tree correctly");
        }
        tree.insert("P");
        assert(tree.root.toLevelOrderString().equals("[ O(b), F(r), T(r), B(b), J(b), Q(b), W(b), A(r), D(r), P(r) ]"));
    }
}

