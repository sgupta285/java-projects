import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Stack;


public class IterableMultiKeyRBT<T extends Comparable<T>> extends RedBlackTree<KeyListInterface<T>> implements IterableMultiKeySortedCollectionInterface<T> {
 private Comparable<T> startPoint;
 private int numKeys;

 /**
 * Inserts value into tree that can store multiple objects per key by keeping
 * lists of objects in each node of the tree.
 *
 * @param key object to insert
 * @return true if a new node was inserted, false if the key was added into an existing node
 */
 @Override
 public boolean insertSingleKey(T key) {
 KeyList<T> newKeyList = new KeyList<>(key);
 Node<KeyListInterface<T>> duplicateNode = findNode(newKeyList);
 if (duplicateNode != null) {
 duplicateNode.data.addKey(key);
 numKeys++;
 return false;
 } else {
 super.insert(newKeyList);
 numKeys++;
 return true;
 }
 }

 /**
 * @return the number of values in the tree.
 */
 @Override
 public int numKeys() {
 return numKeys;
 }

 /**
 * Returns an iterator that does an in-order iteration over the tree.
 */
 @Override
 public Iterator<T> iterator() {
 return new Iterator<T>() {
 Stack<RBTNode<KeyListInterface<T>>> stack = getStartStack();
 Iterator<T> current = null;
 T nextKey = null;

 @Override
 public boolean hasNext() {
 if (nextKey != null) {
 return true;
 }
 while ((current == null || !current.hasNext())
 && !stack.isEmpty()) {
 RBTNode<KeyListInterface<T>> node = stack.pop();
 current = node.data.iterator();
 if (node.down[1] != null) {
 RBTNode<KeyListInterface<T>> current = (RBTNode<KeyListInterface<T>>) node.down[1];
 while (current != null) {
 stack.push(current);
 current = (RBTNode<KeyListInterface<T>>) current.down[0];
 }
 }
 }
 if (current != null && current.hasNext()) {
 nextKey = current.next();
 return true;
 }

 return false;
 }

 @Override
 public T next() {
 if (!hasNext()) {
 throw new NoSuchElementException();
 }
 T key = nextKey;
 nextKey = null;
 return key;
 }
 };
 }

 protected Stack<RBTNode<KeyListInterface<T>>> getStartStack() {
 Stack<RBTNode<KeyListInterface<T>>> stack = new Stack<>();
 RBTNode<KeyListInterface<T>> currentNode = (RBTNode<KeyListInterface<T>>) this.root;
 while (currentNode != null) {
 Iterator<T> keyIterator = currentNode.data.iterator();
 T headKey = keyIterator.hasNext() ? keyIterator.next() : null;



 if (startPoint == null || startPoint.compareTo(headKey) <= 0) {
 stack.push(currentNode);
 currentNode = (RBTNode<KeyListInterface<T>>) currentNode.down[0];
 } else {
 currentNode = (RBTNode<KeyListInterface<T>>) currentNode.down[1];
 }
 }
 return stack;
 }


 /**
 * Sets the starting point for iterations. Future iterations will start at the
 * starting point or the key closest to it in the tree. This setting is remembered
 * until it is reset. Passing in null disables the starting point.
 *
 * @param startPoint the start point to set for iterations
 */
 @Override
 public void setIterationStartPoint(Comparable<T> startPoint) {
 this.startPoint = startPoint;
 }

 /**
 * Calls clear method from BinarySearchTree and sets numKeys to 0
 */
 @Override
 public void clear() {
 super.clear();
 numKeys = 0;
 }

}
