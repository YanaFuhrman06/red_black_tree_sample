# P101 Binary Search Tree (CS 400)

**Course:** CS 400 – Spring 2025  
**Lecturer:** Florian Heimerl  
**Author:** Yana Fuhrman (<yfuhrman@wisc.edu>)    

> **Note:** This project is part of an academic assignment demonstrating Binary Search Tree (BST) and Red-Black Tree (RBT) implementations.  
> The code includes embedded test methods designed for educational verification and grading purposes.

---

## Project Overview

This repository provides an implementation of a **Binary Search Tree (BST)** and its extension into a **Red-Black Tree (RBT)**, with supporting node classes and integrated tests.

---

## Project Structure

### **BinarySearchTree.java**
- Generic BST implementation for `Comparable` elements.  
- **Core operations:**
  - `insert(T data)`: Inserts an element (rejects nulls).
  - `contains(Comparable<T> data)`: Checks if an element exists in the tree.
  - `size()`: Returns the number of elements.
  - `isEmpty()`: Returns true if no elements exist.
  - `clear()`: Removes all elements.
- **Helper methods:**
  - `insertHelper(BinaryTreeNode<T> newNode, BinaryTreeNode<T> subtree)`
  - `containsHelper(Comparable<T> data, BinaryTreeNode<T> subtree)`
- **Internal state:**
  - `root: BinaryTreeNode<T>`
  - `size: int`
- **Built-in test methods:**  
  - `test1()` … `test7()` test insertion, search, size, and string representations.

---

### **BinaryTreeNode.java**
- Generic node class used in BST.
- **Fields:**
  - `data: T`
  - `up`: parent reference
  - `left`, `right`: child references
- **Accessors:**
  - `getData()`, `childLeft()`, `childRight()`, `parent()`
- **Mutators:**
  - `setData()`, `setParent()`, `setChildLeft()`, `setChildRight()`
- **Utility methods:**
  - `isRightChild()`
  - `toString()`
  - `toLevelOrderString()` — returns nodes in level-order
  - `toInOrderString()` — returns nodes in in-order

---

### **RBTNode.java**
- Extends `BinaryTreeNode<T>` to include Red-Black Tree color logic.
- **Additional features:**
  - `isRed` flag for color state.
  - Methods: `isRed()`, `flipColor()`
  - Color indicators in `toString()` — `(r)` for red, `(b)` for black.
- Provides type-safe overrides for `left`, `right`, and `parent` references as `RBTNode<T>`.

---

### **RedBlackTree.java**
- Extends `BinarySearchTree<T>` with **Red-Black Tree balancing behavior**.
- **insert(T data):**
  - Validates non-null input.
  - Inserts node as red, then calls `ensureRedProperty()` to restore RBT invariants.
  - Root is enforced to be black.
- **Rotation & balancing:**
  - `rotateLeft(RBTNode<T> node)`
  - `rotateRight(RBTNode<T> node)`
  - `ensureRedProperty(RBTNode<T> newNode)` — handles recoloring and rotations.
- **JUnit Tests (embedded):**
  - `testInsertIntoEmptyTree`
  - `testInsertWithRecoloring`
  - `testFromQuiz`
- Tests confirm correct color distribution and structure using `toLevelOrderString()` and `isRed()`.

---

## Build & Run Instructions

### **Prerequisites**
- Java Development Kit (JDK 11+)
- JUnit 5 (if executing tests independently)

### **Compile**
```bash
javac BinarySearchTree.java BinaryTreeNode.java RBTNode.java RedBlackTree.java
