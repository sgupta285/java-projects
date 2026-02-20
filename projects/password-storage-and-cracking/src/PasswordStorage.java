//////////// FILE HEADER (INCLUDE IN EVERY FILE) //////////////////////////
//
// Title: PO9
// Course: Spring 2023
//
// Author: Srijan Gupta
// Email: sgupta285@wisc.edu
// Lecturer: Hobbes LeGault
//
//////////////////// PAIR PROGRAMMERS COMPLETE THIS SECTION ///////////////////
//
// Partner Name: None
// Partner Email: None
// Partner Lecturer's Name: None
//
// VERIFY THE FOLLOWING BY PLACING AN X NEXT TO EACH TRUE STATEMENT:
// _X_ Write-up states that pair programming is allowed for this .
// _X_ We have both read and understand the course Pair Programming Policy.
// _X_ We have registered our team prior to the team registration deadline.
//
///////////////////////// ALWAYS CREDIT OUTSIDE HELP //////////////////////////
//
// Persons: None
// Online Sources: None
//
///////////////////////////////////////////////////////////////////////////////
import java.util.NoSuchElementException;

public class PasswordStorage {

 protected PasswordNode root; //the root of this BST that contains passwords
 private int size; //how many passwords are in the BST
 private final Attribute COMPARISON_CRITERIA;

 /**
 * Constructor that creates an empty BST and sets the comparison criteria.
 * @param comparisonCriteria, the Attribute that will be used to determine order in the tree
 */
 public PasswordStorage(Attribute comparisonCriteria) {
 this.root = null;
 this.size = 0;
 this.COMPARISON_CRITERIA = comparisonCriteria;
 }

 /**
 * Getter for this BST's criteria for determining order in the three
 * @return the Attribute that is being used to make comparisons in the tree
 */
 public Attribute getComparisonCriteria() {
 return COMPARISON_CRITERIA;
 }

 /**
 * Getter for this BST's size.
 * @return the size of this tree
 */
 public int size() {
 return size;
 }

 /**
 * Determines whether or not this tree is empty.
 * @return true if it is empty, false otherwise
 */
 public boolean isEmpty() {
 return size == 0;
 }

 /**
 * Provides in-order String representation of this BST, with each Password on its own line. The
 * String representation ends with a newline character ('\n')
 * @return this BST as a string
 */
 @Override
 public String toString() {
 return toStringHelper(this.root);
 }

 /**
 * Recursive method the uses an in-order traversal to create the string representation of this tree.
 * @param currentNode, the root of the current tree
 * @return the in-order String representation of the tree rooted at current node
 */
 private String toStringHelper(PasswordNode currentNode) {
 String string = "";

 // base case 1
 if (currentNode == null) {
 return string;
 }
 // base case 2
 if (currentNode.isLeafNode()) {
 return currentNode.getPassword().toString() + "\n";
 }

 // Recursive code
 if (currentNode.hasLeftChild()) {
 string += toStringHelper(currentNode.getLeft());
 }
 string += currentNode.getPassword().toString() + "\n";
 if (currentNode.hasRightChild()) {
 string += toStringHelper(currentNode.getRight());
 }
 return string;
 }

 /**
 * Determines whether or not this tree is actually a valid BST.
 * @return true if it is a BST, false otherwise
 */
 public boolean isValidBST() {
 return isValidBSTHelper(this.root, Password.getMinPassword(), Password.getMaxPassword());
 }

 /**
 * Recurisvely determines if the the tree rooted at the current node is a valid BST. That is, every
 * value to the left of currentNode is "less than" the value in currentNode and every value to the
 * right of it is "greater than" it.
 *
 * @param currentNode, the root node of the current tree
 * @param lowerBound, the smallest possible password
 * @param upperBound, the largest possible password
 * @return true if the tree rooted at currentNode is a BST, false otherwise
 */
 private boolean isValidBSTHelper(PasswordNode currentNode, Password lowerBound, Password upperBound) {
 if (currentNode == null) {
 return true;
 }

 // BASE CASE 1: the tree rooted at currentNode is empty, which does not violate any BST rules
 if(currentNode.isLeafNode() && currentNode.getPassword().compareTo(upperBound, COMPARISON_CRITERIA) <= 0 &&
 currentNode.getPassword().compareTo(lowerBound, COMPARISON_CRITERIA) >= 0) {
 return true;
 }

 // BASE CASE 2: the current Password is outside of the upper OR lower bound for this subtree, which is against
 // the rules for a valid BST

 // If we do not have a base case situation, we must use recursion to verify currentNode's child subtrees
 if(currentNode.getPassword().compareTo(upperBound, COMPARISON_CRITERIA) > 0 ||
 currentNode.getPassword().compareTo(lowerBound, COMPARISON_CRITERIA) < 0) {
 return false;
 }

 // RECURSIVE CASE 1: Check that the left subtree contains only Passwords greater than lowerBound and less than
 // currentNode's Password; return false if this property is NOT satisfied
 boolean test = false;
 if(currentNode.hasLeftChild()){
 test = isValidBSTHelper(currentNode.getLeft(), lowerBound, currentNode.getPassword());
 }

 // RECURSIVE CASE 2: Check that the right subtree contains only Passwords greater than currentNode's Password
 // and less than upperBound; return false if this property is NOT satisfied
 if(currentNode.hasRightChild()){
 test = isValidBSTHelper(currentNode.getRight(), currentNode.getPassword(), upperBound);
 }

 // COMBINE RECURSIVE CASE ANSWERS: this is a valid BST if and only if both case 1 and 2 are valid
 return test;
 }

 /**
 * Returns the password that matches the criteria of the provided key.
 * Ex. if the COMPARISON CRITERIA is OCCURRENCE and the key has an occurrence of 10
 * it will return the password stored in the tree with occurrence of 10
 * @param key, the password that contains the information for the password we are searching for
 * @return the Password that matches the search criteria, if it does not exist in the tree it this will be null
 */
 public Password lookup(Password key) {
 return lookupHelper(key, root);
 }

 /**
 * Recursive helper method to find the matching password in this BST
 * @param key, password containing the information we are searching for
 * @param currentNode, the node that is the current root of the tree
 * @return the Password that matches the search criteria, if it does not exist in the tree it this will be null
 */
 private Password lookupHelper(Password key, PasswordNode currentNode) {
 // base case 1
 if (currentNode == null) {
 return null;
 }
 // base case 2
 if(currentNode.getPassword().compareTo(key, COMPARISON_CRITERIA) == 0) {
 return currentNode.getPassword();
 }
 // base case 3
 if (currentNode.isLeafNode()) {
 return null;
 }

 // recursive case
 if(key.compareTo(currentNode.getPassword(), COMPARISON_CRITERIA) < 0) {
 return lookupHelper(key, currentNode.getLeft());
 }
 else {
 return lookupHelper(key, currentNode.getRight());
 }
 }

 /**
 * Returns the best (max) password in this BST
 *
 * @return the best password in this BST
 * @throws NoSuchElementException if the BST is empty
 */
 public Password getBestPassword() {
 if(isEmpty()) {
 throw new NoSuchElementException();
 }

 PasswordNode curr = root;
 while(!curr.isLeafNode()) {
 curr = curr.getRight();
 }
 return curr.getPassword();
 }

 /**Returns the worst password in this BST
 *
 * @return the worst password in this BST
 * @throws NoSuchElementException if the BST is empty
 */
 public Password getWorstPassword() {
 if(isEmpty()) {
 throw new NoSuchElementException();
 }

 PasswordNode curr = root;
 while(!curr.isLeafNode()) {
 curr = curr.getLeft();
 }
 return curr.getPassword();
 }

 /**
 * Adds the Password to this BST.
 * @param toAdd, the password to be added to the tree
 * @throws IllegalArgumentException if the (matching) password object is already in the tree
 */
 public void addPassword(Password toAdd) {
 boolean added = addPasswordHelper(toAdd, root); // calling method
 if(!added) {
 throw new IllegalArgumentException(); // if password is already in use
 }
 else {
 size++; // if password is added
 }
 }

 /**
 * Recursive helper that traverses the tree and adds the password where it belongs
 * @param toAdd, the password to add to the tree
 * @param currentNode, the node that is the current root of the (sub)tree
 * @return true if it was successfully added, false otherwise
 */
 private boolean addPasswordHelper(Password toAdd, PasswordNode currentNode) {
 // base case
 if (currentNode == null) {
 root = new PasswordNode(toAdd);
 return true;
 }

 // recursive case
 if(toAdd.compareTo(currentNode.getPassword(), COMPARISON_CRITERIA) < 0) { // left side
 if (currentNode.getLeft() == null) {
 currentNode.setLeft(new PasswordNode(toAdd));
 return true;
 }
 else {
 return addPasswordHelper(toAdd, currentNode.getLeft());
 }
 }
 else if(toAdd.compareTo(currentNode.getPassword(), COMPARISON_CRITERIA) > 0) { // right side
 if (currentNode.getRight() == null) {
 currentNode.setRight(new PasswordNode(toAdd));
 return true;
 }
 else { // if equal
 return addPasswordHelper(toAdd, currentNode.getRight());
 }
 }
 else {
 return false;
 }
 }

 /**
 * Removes the matching password from the tree
 * @param toRemove, the password to be removed from the tree
 * @throws NoSuchElementException if the password is not in the tree
 */
 public void removePassword(Password toRemove) {
 if (lookup(toRemove) == null) { // if nothing to remove
 throw new NoSuchElementException();
 }
 else if (size == 1) { // changes if only one password
 root = null;
 size = 0;
 }
 else {
 PasswordNode node = removePasswordHelper(toRemove, root);
 size--;
 if(toRemove.toString().equals(root.getPassword().toString()))
 root = node; // updates root
 }
 }

 /**
 * Recursive helper method to that removes the password from this BST.
 * @param toRemove, the password to be removed from the tree
 * @param currentNode, the root of the tree we are removing from
 * @return the PasswordNode representing the NEW root of this subtree now that toRemove
 * has been removed. This may still be currentNode, or it may have changed!
 */
 private PasswordNode removePasswordHelper(Password toRemove, PasswordNode currentNode) {
 //TODO: MUST BE IMPLEMENTED RECURSIVELY

 //BASE CASE: current tree is empty
 if (currentNode == null) {
 return null;
 }

 //RECURSIVE CASE: toRemove is in the left subtree, continue searching
 if(toRemove.compareTo(currentNode.getPassword(),COMPARISON_CRITERIA) < 0)
 currentNode.setLeft(removePasswordHelper(toRemove, currentNode.getLeft()));

 //RECURSIVE CASE: toRemove is in the right subtree, continue searching
 else if(toRemove.compareTo(currentNode.getPassword(), COMPARISON_CRITERIA) > 0)
 currentNode.setRight(removePasswordHelper(toRemove, currentNode.getRight()));

 //otherwise we found the node to remove!
 else {
 //BASE CASE: current node has no children
 if(currentNode.numberOfChildren() == 0) {
 return null;
 }

 //BASE CASE(S): current node has one child (one for the left and right respectively)
 else if (currentNode.hasLeftChild() && !currentNode.hasRightChild()) {
 currentNode = currentNode.getLeft(); // checks only for left child
 }
 else if(currentNode.hasRightChild() && !currentNode.hasLeftChild())
 currentNode = currentNode.getRight(); // checks only for right child
 //RECURSIVE CASE: currentNode has 2 children
 else {

 //1)Find the predecessor password [HINT: Write a private helper method!]
 PasswordNode predecessor = new PasswordNode(removePasswordHelpersHelper(currentNode));

 //2)Make new node for the predecessor password. It should have same left and right subtree as the current node.
 predecessor.setLeft(currentNode.getLeft());
 predecessor.setRight(currentNode.getRight());

 //3)Replace currentNode with the new predecessor node
 currentNode = predecessor;
 //4)Remove the (duplicate) predecessor from the current tree and update the left subtree
 currentNode.setLeft(removePasswordHelper(predecessor.getPassword(), currentNode.getLeft()));
 }
 }
 return currentNode;
 }

 /**
 * Finds the predecessor password
 * @param currentNode - node to remove
 * @return the predecessor password to the node removed
 */
 private Password removePasswordHelpersHelper(PasswordNode currentNode){
 currentNode = currentNode.getLeft();
 while(currentNode.hasRightChild()) {
 currentNode = currentNode.getRight();
 }
 return currentNode.getPassword();
 }
}