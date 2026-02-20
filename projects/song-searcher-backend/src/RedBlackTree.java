// --== Fall 2023 File Header Information ==--
// Name: Srijan Gupta
// Email: sgupta285@wisc.edu
// Group: B02
// TA: Zheyang
// Lecturer: Gary Dahl
// Notes to Grader: <optional extra notes>

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import static org.junit.jupiter.api.Assertions.assertEquals;
public class RedBlackTree<T extends Comparable<T>> extends BinarySearchTree<T> {

 protected static class RBTNode<T> extends Node<T> {
 public int blackHeight = 0;
 public RBTNode(T data) { super(data); }
 public RBTNode<T> getUp() { return (RBTNode<T>)this.up; }
 public RBTNode<T> getDownLeft() { return (RBTNode<T>)this.down[0]; }
 public RBTNode<T> getDownRight() { return (RBTNode<T>)this.down[1]; }
 }
 protected void enforceRBTreePropertiesAfterInsert(RBTNode<T> newNode) {
 // If the new node is the root, set its black height to 1
 if (newNode == root) {
 newNode.blackHeight = 1;
 return;
 }

 RBTNode<T> parent = newNode.getUp();
 RBTNode<T> grandParent = (parent != null) ? parent.getUp() : null;

 if (parent == null || parent.blackHeight == 1) {
 return;
 }
 RBTNode<T> aunt = (parent == grandParent.getDownRight()) ? grandParent.getDownLeft() : grandParent.getDownRight();

 if (aunt != null && aunt.blackHeight == 0) {
 parent.blackHeight = 1;
 grandParent.blackHeight = 0;
 aunt.blackHeight = 1;
 enforceRBTreePropertiesAfterInsert(grandParent);
 } else if (parent == grandParent.getDownLeft()) {
 if (newNode.isRightChild()) {
 rotate(newNode, parent);
 parent = newNode;
 }
 rotate(parent, grandParent);
 parent.blackHeight = 1;
 grandParent.blackHeight = 0;
 } else {
 if (!newNode.isRightChild()) {
 rotate(newNode, parent);
 parent = newNode;
 }
 rotate(parent, grandParent);
 parent.blackHeight = 1;
 grandParent.blackHeight = 0;
 }

 ((RBTNode<T>) root).blackHeight = 1;
 }
 @Override
 public boolean insert(T key) {
 RBTNode<T> newNode = new RBTNode<>(key);
 insertHelper(newNode);
 enforceRBTreePropertiesAfterInsert(newNode);
 return true;
 }
 @Test
 public void testcase1() {
 RedBlackTree<Integer> tree = new RedBlackTree<>();
 int[] values = {10, 5};
 for (int value : values) {
 tree.insert(value);
 }
 Assertions.assertEquals("[ 10, 5 ]", tree.toLevelOrderString());
 Assertions.assertEquals(2, tree.size());
 Assertions.assertEquals(true, tree.contains(5));
 Assertions.assertEquals(true, tree.contains(10));
 Assertions.assertEquals(false, tree.contains(15));
 Assertions.assertEquals(false, tree.contains(20));
 }

 @Test
 public void testcase2() {
 RedBlackTree<Integer> tree = new RedBlackTree<>();
 int[] values = {20, 10, 30, 5, 15};
 for (int value : values) {
 tree.insert(value);
 }
 Assertions.assertEquals("[ 20, 10, 30, 5, 15 ]", tree.toLevelOrderString());
 Assertions.assertEquals(5, tree.size());
 Assertions.assertEquals(true, tree.contains(5));
 Assertions.assertEquals(true, tree.contains(10));
 Assertions.assertEquals(true, tree.contains(20));
 Assertions.assertEquals(false, tree.contains(25));
 }

 @Test
 public void testcase3() {
 RedBlackTree<Integer> tree = new RedBlackTree<>();
 int[] values = {50, 25, 75, 10, 30, 60, 90, 5, 15, 35};
 for (int value : values) {
 tree.insert(value);
 }
 Assertions.assertEquals("[ 50, 25, 75, 10, 30, 60, 90, 5, 15, 35 ]", tree.toLevelOrderString());
 Assertions.assertEquals(10, tree.size());
 Assertions.assertEquals(true, tree.contains(10));
 Assertions.assertEquals(true, tree.contains(35));
 Assertions.assertEquals(false, tree.contains(100));
 Assertions.assertEquals(false, tree.contains(45));
 }
}
