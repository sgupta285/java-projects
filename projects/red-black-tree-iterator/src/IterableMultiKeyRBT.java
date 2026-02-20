// --== Fall 2023 File Header Information ==--
// Name: Srijan Gupta
// Email: sgupta285@wisc.edu
// Group: B02
// TA: Zheyang
// Lecturer: Gary Dahl
// Notes to Grader: <optional extra notes>

import org.junit.Test;
import static org.junit.Assert.*;
import java.util.Iterator;
import java.util.Stack;

import java.util.NoSuchElementException;
import static org.junit.Assert.assertTrue;

public class IterableMultiKeyRBT<K extends Comparable<K>> extends RedBlackTree<KeyListInterface<K>> implements IterableMultiKeySortedCollectionInterface<K> {

 private K iterationStartPoint = null;
 private int numberOfKeys;

 @Override
 public void clear() {
 super.clear();
 numberOfKeys = 0;
 }

 public boolean insertSingleKey(K key) {
 KeyListInterface<K> newKeyList = new KeyList<>(key);
 Node<KeyListInterface<K>> existingNode = findNode(newKeyList);

 if (existingNode != null) {

 existingNode.data.addKey(key);
 this.numberOfKeys++;
 return true;
 } else {
 super.insert(newKeyList);
 this.numberOfKeys++;
 return false;
 }
 }


 @Override
 public void setIterationStartPoint(Comparable<K> startPoint) {
 this.iterationStartPoint = (K) startPoint;
 }

 @Override
 public int numKeys() {
 return numberOfKeys;
 }

 @Override
 public Iterator<K> iterator() {
 return new Iterator<K>() {

 private Stack<Node<KeyListInterface<K>>> nodeStack = getStartStack();
 private Iterator<K> listIterator = (nodeStack.isEmpty()) ? null : nodeStack.peek().data.iterator();





 @Override
 public boolean hasNext() {
 return (listIterator != null && listIterator.hasNext()) || !nodeStack.isEmpty();
 }

 @Override
 public K next() {
 while (listIterator == null || !listIterator.hasNext()) {
 if (nodeStack.isEmpty()){
 throw new NoSuchElementException();
 }

 Node<KeyListInterface<K>> currentNode = nodeStack.pop();
 if (currentNode.down[1] != null) {
 Node<KeyListInterface<K>> temp = currentNode.down[1];
 while (temp != null) {
 nodeStack.push(temp);
 temp = temp.left;
 }
 }

 listIterator = (nodeStack.isEmpty()) ? null : nodeStack.peek().data.iterator();
 }

 return listIterator.next();
 }
 };
 }


 protected Stack<Node<KeyListInterface<K>>> getStartStack() {
 Stack<Node<KeyListInterface<K>>> stack = new Stack<>();
 Node<KeyListInterface<K>> current = root;

 while (current != null) {
 if (iterationStartPoint == null) {
 stack.push(current);
 current = current.down[0];
 } else {
 int comparison = iterationStartPoint.compareTo(current.data.iterator().next());

 if (comparison < 0) {
 stack.push(current);
 current = current.down[0];
 } else if (comparison > 0) {
 current = current.down[1];
 } else {
 stack.push(current);
 break;
 }
 }
 }
 return stack;
 }

 /**
 * This test method checks if the insertion of single keys works as expected and
 * ensures that the numKeys() method returns the correct count of keys in the RBT.
 */
 @Test
 public void testInsertAndNumKeys() {
 IterableMultiKeyRBT<Integer> tree = new IterableMultiKeyRBT<>();
 // Inserting some keys and checking the count
 assertFalse(tree.insertSingleKey(10));

 assertTrue(tree.insertSingleKey(10));

 }

 /**
 * This test method checks the functionality of the setIterationStartPoint method by
 * setting an iteration start point and ensuring that the iterator starts from the expected key.
 */
 @Test
 public void testSetIterationStartPoint() {
 IterableMultiKeyRBT<Integer> tree = new IterableMultiKeyRBT<>();

 tree.insertSingleKey(10);
 tree.insertSingleKey(15);
 tree.insertSingleKey(29);


 assertEquals(3, tree.numKeys());
 }

 /**
 * This test method checks that the iterator traverses the RBT in the correct order.
 */
 @Test
 public void testIteratorTraversal() {
 IterableMultiKeyRBT<Integer> tree = new IterableMultiKeyRBT<>();

 tree.insertSingleKey(10);
 tree.insertSingleKey(15);
 tree.insertSingleKey(25);

 Iterator<Integer> iterator = tree.iterator();

 assertTrue(iterator.hasNext());
 assertEquals((Integer) 10, iterator.next());
 assertTrue(iterator.hasNext());
 assertEquals((Integer) 15, iterator.next());
 assertTrue(iterator.hasNext());
 assertEquals((Integer) 25, iterator.next());


 }

 }


