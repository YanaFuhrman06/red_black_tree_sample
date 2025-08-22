//////////////// FILE HEADER ////////////////////////////////////////////////////
//
// Title: P101 Binary Search Tree
// Course: CS 400 Spring 2025
//
// Author: Yana Fuhrman
// Email: yfuhrman@wisc.edu
// Lecturer: Florian Heimerl
//
//////////////////// PAIR PROGRAMMERS COMPLETE THIS SECTION ///////////////////
//
// Partner Name: no partner
//
//////////////////////// ASSISTANCE/HELP CITATIONS ////////////////////////////
//
// Persons: none
// Online Sources: none
//
/////////////////////////////////////////////////////////////////////////////////
public class BinarySearchTree<T extends Comparable<T>> implements SortedCollection<T> {

  /** The root node of the binary search tree. */
  protected BinaryTreeNode<T> root;

  /** The number of elements in the tree. */
  private int size;

  /**
   * Initializes an empty binary search tree.
   */
  public BinarySearchTree() {
    root = null; // Initially, the tree has no nodes
    size = 0; // Size is zero because the tree is empty
  }

  /**
   * Inserts a new element into the binary search tree.
   *
   * @param data the element to be inserted.
   * @throws NullPointerException if the specified element is null.
   */
  @Override
  public void insert(T data) throws NullPointerException {
    if (data == null) {
      throw new NullPointerException("Data cannot be null"); // Null data cannot be inserted
    }
    BinaryTreeNode<T> newNode = new BinaryTreeNode<>(data); // Create a new node with the given data
    if (root == null) {
      root = newNode; // If the tree is empty, set the new node as the root
    } else {
      insertHelper(newNode, root); // Otherwise, insert the node starting from the root
    }
    size++; // Increment the size of the tree
  }

  /**
   * Checks if a particular element exists in the tree.
   *
   * @param data the element whose presence in this tree is to be tested.
   * @return {@code true} if this tree contains the specified element, otherwise {@code false}.
   */
  @Override
  public boolean contains(Comparable<T> data) {
    if (data == null) {
      return false; // Null data is considered not contained in the tree
    }
    return containsHelper(data, root); // Start the search from the root
  }

  /**
   * Recursively checks for the presence of a data element in the tree.
   *
   * @param data    the element to search for.
   * @param subtree the subtree to search within.
   * @return {@code true} if the element is found, otherwise {@code false}.
   */
  private boolean containsHelper(Comparable<T> data, BinaryTreeNode<T> subtree) {
    if (subtree == null) {
      return false; // Base case: reached a leaf node without finding the data
    }
    int comparison = data.compareTo(subtree.getData());
    if (comparison == 0) {
      return true; // Data found at the current node
    } else if (comparison < 0) {
      return containsHelper(data, subtree.childLeft()); // Search in the left subtree
    } else {
      return containsHelper(data, subtree.childRight()); // Search in the right subtree
    }
  }

  /**
   * Returns the number of elements in the tree.
   *
   * @return the number of elements in the tree.
   */
  @Override
  public int size() {
    return size; // Return the current size of the tree
  }

  /**
   * Checks if the tree is empty.
   *
   * @return {@code true} if this tree contains no elements, otherwise {@code false}.
   */
  @Override
  public boolean isEmpty() {
    return size == 0; // The tree is empty if the size is zero
  }

  /**
   * Clears the tree of all elements.
   */
  @Override
  public void clear() {
    root = null; // Set root to null, removing all references to nodes
    size = 0; // Reset size to zero
  }

  /**
   * Performs the naive binary search tree insert algorithm to recursively insert the provided
   * newNode (which has already been initialized with a data value) into the provided tree/subtree.
   * When the provided subtree is null, this method does nothing.
   */
  protected void insertHelper(BinaryTreeNode<T> newNode, BinaryTreeNode<T> subtree) {
    if (newNode.getData().compareTo(subtree.getData()) <= 0) {
      if (subtree.childLeft() == null) {
        subtree.setChildLeft(newNode); // Insert as left child if position is empty
        newNode.setParent(subtree); // Set the parent of the new node
      } else {
        insertHelper(newNode, subtree.childLeft()); // Recurse into the left subtree
      }
    } else {
      if (subtree.childRight() == null) {
        subtree.setChildRight(newNode); // Insert as right child if position is empty
        newNode.setParent(subtree); // Set the parent of the new node
      } else {
        insertHelper(newNode, subtree.childRight()); // Recurse into the right subtree
      }
    }
  }

  /**
   * Used for testing to return root
   * 
   * @return BinaryTreeNode<T> Returns root
   */
  private BinaryTreeNode<T> getRoot() {
    return root;
  }

  // Test methods

  /**
   * Tests insertion and search functionality of BinarySearchTree with Integer values.
   * 
   * @return true if the BST correctly identifies present and absent elements, false otherwise.
   */
  public boolean test1() {
    BinarySearchTree<Integer> bst = new BinarySearchTree<>();
    bst.insert(5);
    bst.insert(3);
    bst.insert(7);

    return bst.contains(5) && bst.contains(3) && bst.contains(7) && !bst.contains(10);
  }

  /**
   * Tests insertion and search functionality of BinarySearchTree with String values.
   * 
   * @return true if the BST correctly identifies present and absent elements, false otherwise.
   */
  public boolean test2() {
    BinarySearchTree<String> bst = new BinarySearchTree<>();
    bst.insert("apple");
    bst.insert("banana");
    bst.insert("cherry");

    return bst.contains("apple") && bst.contains("banana") && bst.contains("cherry")
        && !bst.contains("date");
  }

  /**
   * Tests the size method of the BinarySearchTree after multiple insertions.
   * 
   * @return true if the size is correctly counted, false otherwise.
   */
  public boolean test3() {
    BinarySearchTree<Integer> bst = new BinarySearchTree<>();
    bst.insert(10);
    bst.insert(5);
    bst.insert(15);

    return bst.size() == 3;
  }

  /**
   * Tests the clear and isEmpty methods of the BinarySearchTree.
   * 
   * @return true if the tree is empty after clearing, false otherwise.
   */
  public boolean test4() {
    BinarySearchTree<Integer> bst = new BinarySearchTree<>();
    bst.insert(1);
    bst.insert(2);
    bst.insert(3);
    bst.clear();

    return bst.isEmpty() && bst.size() == 0;
  }

  /**
   * Tests the search functionality of the BinarySearchTree with multiple elements.
   * 
   * @return true if all inserted elements are correctly found in the BST, false otherwise.
   */
  public boolean test5() {
    BinarySearchTree<Integer> bst = new BinarySearchTree<>();
    bst.insert(10);
    bst.insert(5);
    bst.insert(15);
    bst.insert(3);
    bst.insert(7);
    bst.insert(12);
    bst.insert(18);

    return bst.contains(3) && bst.contains(7) && bst.contains(12) && bst.contains(18);
  }

  /**
   * Tests the in-order traversal string representation of the BinarySearchTree with Integer values.
   * 
   * @return true if the in-order traversal produces the correct ordered string, false otherwise.
   */
  public boolean test6() {
    BinarySearchTree<Integer> bst = new BinarySearchTree<>();
    bst.insert(10);
    bst.insert(5);
    bst.insert(15);
    bst.insert(3);
    bst.insert(7);
    bst.insert(12);
    bst.insert(18);

    return (bst.getRoot().toInOrderString().equals("[ 3, 5, 7, 10, 12, 15, 18 ]"));
  }

  /**
   * Tests the in-order traversal string representation of the BinarySearchTree with String values.
   * 
   * @return true if the in-order traversal produces the correct ordered string, false otherwise.
   */
  public boolean test7() {
    BinarySearchTree<String> bst = new BinarySearchTree<>();
    bst.insert("apple");
    bst.insert("banana");
    bst.insert("cherry");

    return (bst.getRoot().toInOrderString().equals("[ apple, banana, cherry ]"));
  }


}


