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
public class PasswordCrackingTester {

 /**
 * Validates the constructor and accessor methods of PasswordStorage, specifically the
 * getComparisonCriteria(), size(), and isEmpty() methods, as well as accessing the
 * protected data field root.
 *
 * Be sure to try making multiple PasswordStorage objects with different Attributes.
 * @return true if the basic accessor methods work as expected, false otherwise
 */
 public static boolean testBasicPasswordStorageMethods() {
 try {
 // Make storages with diff attributes
 PasswordStorage tree1 = new PasswordStorage(Attribute.OCCURRENCE);
 PasswordStorage tree2 = new PasswordStorage(Attribute.STRENGTH_RATING);

 // Check comparisonCriteria
 if (tree1.getComparisonCriteria() != Attribute.OCCURRENCE
 || tree2.getComparisonCriteria() != Attribute.STRENGTH_RATING)
 return false;

 // Check size, isEmpty

 if (tree1.size() != 0 || !tree1.isEmpty() || tree2.size() != 0 || !tree2.isEmpty())
 return false;

 // Check roots
 PasswordNode root1 = tree1.root;
 PasswordNode root2 = tree2.root;
 if (root1 != null || root2 != null)
 return false;

 // Add and retest size, isEmpty
 tree1.addPassword(new Password("pwd1", 1));
 tree1.addPassword(new Password("pwd2", 2));
 tree2.addPassword(new Password("pwd3", 3));

 if (tree1.size() != 2 || tree1.isEmpty() || tree2.size() != 1 || tree2.isEmpty())
 return false;

 } catch (Exception e) {
 System.out.println(e);
 return false;
 }

 return true;
 }

 /**
 * Validates the Password class compareTo() method. Create at least two DIFFERENT
 * Password objects and compare them on each of the Attribute values. See the writeup
 * for details on how the various comparisons are expected to work.
 *
 * @return true if Password's compareTo() works as expected, false otherwise
 */
 public static boolean testPasswordCompareTo() {
 try {
 // Create Password objects with different attribute values
 Password pwd1 = new Password("password1", 1);
 Password pwd2 = new Password("password2*", 2);
 Password pwd3 = new Password("password3*", 2);

 //comparisons based on attribute
 if (pwd1.compareTo(pwd2, Attribute.OCCURRENCE) >= 0 ||
 pwd2.compareTo(pwd1, Attribute.OCCURRENCE) <= 0 ||
 pwd2.compareTo(pwd3, Attribute.OCCURRENCE) != 0)
 return false;

 if (pwd1.compareTo(pwd2, Attribute.STRENGTH_RATING) >= 0 ||
 pwd2.compareTo(pwd1, Attribute.STRENGTH_RATING) <= 0 ||
 pwd2.compareTo(pwd3, Attribute.STRENGTH_RATING) != 0)
 return false;

 if (pwd1.compareTo(pwd2, Attribute.HASHED_PASSWORD) <= 0
 || pwd2.compareTo(pwd1, Attribute.HASHED_PASSWORD) >= 0
 || pwd2.compareTo(pwd3, Attribute.HASHED_PASSWORD) >= 0)
 return false;

 } catch (Exception e) {
 return false;
 }

 return true;
 }

 /**
 * Validates the incomplete methods in PasswordNode, specifically isLeafNode(),
 * numberOfChildren(), hasLeftChild() and hasRightChild(). Be sure to test all
 * possible configurations of a node in a binary tree!
 *
 * @return true if the status methods of PasswordNode work as expected, false otherwise
 */
 public static boolean testNodeStatusMethods() {
 try {
 // Create nodes to test with
 PasswordNode leaf = new PasswordNode(new Password("leaf", 10));
 PasswordNode left = new PasswordNode(new Password("left", 20), leaf, null);
 PasswordNode right = new PasswordNode(new Password("right", 30), null, leaf);
 PasswordNode both = new PasswordNode(new Password("two", 25), left, right);

 // Check isLeaf
 if (!leaf.isLeafNode() || left.isLeafNode() || right.isLeafNode() || both.isLeafNode())
 return false;

 // Check numberOfChildren
 if (leaf.numberOfChildren() != 0 || left.numberOfChildren() != 1
 || right.numberOfChildren() != 1 || both.numberOfChildren() != 2)
 return false;

 // Check hasLeftChild
 if (leaf.hasLeftChild() || !left.hasLeftChild() || right.hasLeftChild()
 || !both.hasLeftChild())
 return false;

 // Check hasRightChild
 if (leaf.hasRightChild() || left.hasRightChild())
 return false;

 } catch (Exception e) {
 return false;
 }

 return true;
 }

 // GIVE TO STUDENTS
 public static boolean testToString() {
 try {
 PasswordStorage bst = new PasswordStorage(Attribute.OCCURRENCE);

 // empty is empty string
 String expected = "";
 String actual = bst.toString();
 if (!actual.equals(expected)) {
 System.out.println("toString() does not return the proper value on an empty tree!");
 return false;
 }

 // size one only returns 1 thing
 Password p = new Password("1234567890", 15000);
 PasswordNode rootNode = new PasswordNode(p);

 bst.root = rootNode; // here I am manually building the tree by editing the root node
 // directly to be the node of my choosing

 expected = p.toString() + "\n";
 actual = bst.toString();
 if (!actual.equals(expected))
 return false;


 // big tree returns in-order traversal
 Password p2 = new Password("test", 500);
 Password p3 = new Password("iloveyou", 765);
 Password p4 = new Password("qwerty", 250);
 Password p5 = new Password("admin", 1002);
 Password p6 = new Password("password", 2232);
 Password p7 = new Password("abc123", 2090);

 PasswordNode p4Node = new PasswordNode(p4);
 PasswordNode p3Node = new PasswordNode(p3);
 PasswordNode p7Node = new PasswordNode(p7);
 PasswordNode p6Node = new PasswordNode(p6, p7Node, null);
 PasswordNode p5Node = new PasswordNode(p5, null, p6Node);
 PasswordNode p2Node = new PasswordNode(p2, p4Node, p3Node);
 rootNode = new PasswordNode(p, p2Node, p5Node);
 bst.root = rootNode;

 expected = p4.toString() + "\n" + p2.toString() + "\n" + p3.toString() + "\n" + p.toString()
 + "\n" + p5.toString() + "\n" + p7.toString() + "\n" + p6.toString() + "\n";
 actual = bst.toString();

 if (!actual.equals(expected))
 return false;

 } catch (Exception e) {
 e.printStackTrace();
 return false;
 }

 return true;
 }

 // GIVE TO STUDENTS
 public static boolean testIsValidBST() {
 try {
 PasswordStorage bst = new PasswordStorage(Attribute.OCCURRENCE);

 // empty tree is a valid bst
 /*
 * String expected = ""; String actual = bst.toString();
 */
 if (!bst.isValidBST()) {
 System.out.println("isValidBST() says that an empty tree is not a valid BST!");
 return false;
 }

 // size one is a bst
 Password p = new Password("1234567890", 1000);
 PasswordNode rootNode = new PasswordNode(p);

 bst.root = rootNode; // here I am manually building the tree by editing the root node
 // directly to be the node of my choosing

 if (!bst.isValidBST()) {
 System.out.println("isValidBST() says that a tree of size 1 is not a valid BST!");
 return false;
 }

 Password p2 = new Password("test", 500);
 Password p3 = new Password("iloveyou", 765);
 Password p4 = new Password("qwerty", 250);
 Password p5 = new Password("admin", 1002);
 Password p6 = new Password("password", 2232);
 Password p7 = new Password("abc123", 2090);

 // works on indentifying small obviously invalid tree
 PasswordNode p7Node = new PasswordNode(p7);
 PasswordNode p3Node = new PasswordNode(p3);
 rootNode = new PasswordNode(p, p7Node, p3Node);
 bst.root = rootNode;

 if (bst.isValidBST())
 return false;

 // tree with only one subtree being valid, other subtree has a violation a couple layers deep


 PasswordNode p4Node = new PasswordNode(p4);
 p7Node = new PasswordNode(p7);
 p3Node = new PasswordNode(p3);
 PasswordNode p6Node = new PasswordNode(p6, null, p7Node);
 PasswordNode p5Node = new PasswordNode(p5, null, p6Node);
 PasswordNode p2Node = new PasswordNode(p2, p4Node, p3Node);
 rootNode = new PasswordNode(p, p2Node, p5Node);
 bst.root = rootNode;

 if (bst.isValidBST()) {
 System.out
 .println("isValidBST() says that a tree with only one valid subtree is a valid bst");
 return false;
 }


 // works on valid large tree
 p4Node = new PasswordNode(p4);
 p3Node = new PasswordNode(p3);
 p7Node = new PasswordNode(p7);
 p6Node = new PasswordNode(p6, p7Node, null);
 p5Node = new PasswordNode(p5, null, p6Node);
 p2Node = new PasswordNode(p2, p4Node, p3Node);
 rootNode = new PasswordNode(p, p2Node, p5Node);
 bst.root = rootNode;

 if (!bst.isValidBST())
 return false;

 PasswordNode one = new PasswordNode(p4);
 PasswordNode three = new PasswordNode(p3, one, null);
 PasswordNode two = new PasswordNode(p2, null, three);
 bst.root = two;

 if (bst.isValidBST()) {
 System.out.println("bad bst is valid");
 return false;
 }


 } catch (Exception e) {
 e.printStackTrace();
 return false;
 }

 return true;
 }

 /**
 * tests the lookup method of the PasswordStorage class
 *
 * @return true if and only if all tests are passed
 */
 public static boolean testLookup() {
 try {
 PasswordStorage tree = new PasswordStorage(Attribute.OCCURRENCE);

 Password pwd1 = new Password("password1", 25);
 Password pwd2 = new Password("password2", 20);
 Password pwd3 = new Password("password3", 30);
 Password pwd4 = new Password("password4", 40);

 // insert pwds into tree
 tree.addPassword(pwd1);
 tree.addPassword(pwd2);
 tree.addPassword(pwd3);

 // check if works
 Password found1 = tree.lookup(pwd1);
 if (found1 == null || !found1.equals(pwd1))
 return false;

 Password found2 = tree.lookup(pwd2);
 if (found2 == null || !found2.equals(pwd2))
 return false;

 Password found3 = tree.lookup(pwd3);
 if (found3 == null || !found3.equals(pwd3))
 return false;

 Password notFound = tree.lookup(pwd4);
 if (notFound != null)
 return false;

 } catch (Exception e) {
 System.out.println(e);
 return false;
 }

 return true;
 }

 /**
 * tests the addPassword method of the PasswordStorage class
 * @return true if and only if all tests pass
 */
 public static boolean testAddPassword() {
 try {
 PasswordStorage tree = new PasswordStorage(Attribute.OCCURRENCE);

 // Add passwords to the password storage
 tree.addPassword(new Password("password1", 10));
 tree.addPassword(new Password("password2", 20));
 tree.addPassword(new Password("password3", 30));

 // Check size for additions
 if (tree.size() != 3)
 return false;

 // Check attempt to add copy
 try {
 tree.addPassword(new Password("password2", 20));
 return false;
 } catch (IllegalArgumentException e) {}

 if (tree.size() != 3)
 return false;
 } catch (Exception e) {
 System.out.println(e);
 return false;
 }

 return true;
 }

 /**
 * tests the removePassword method of the PasswordStorage class
 * @return true if and on ly if all tests pass
 */
 public static boolean testRemovePassword() {
 try {
 PasswordStorage tree = new PasswordStorage(Attribute.OCCURRENCE);

 // insert some passwords
 Password pwd1 = new Password("password1", 25);
 Password pwd2 = new Password("password2", 20);
 Password pwd3 = new Password("password3", 30);
 tree.addPassword(pwd1);
 tree.addPassword(pwd2);
 tree.addPassword(pwd3);

 // Check size
 if (tree.size() != 3) {
 return false;
 }

 // Remove #2 and check
 tree.removePassword(pwd2);
 if (tree.size() != 2 || tree.lookup(pwd2) != null) {
 return false;
 }

 PasswordNode root = tree.root;
 if (root.getRight() != null &&
 root.getRight().getPassword().equals(pwd2))
 return false;

 // Remove root
 tree.removePassword(pwd1);

 // Check was removed
 if (tree.size() != 1 ||
 tree.lookup(pwd1) != null)
 return false;

 // Remove #3
 tree.removePassword(pwd3);

 // Check is empty
 if (tree.size() != 0 || tree.lookup(pwd3) != null)
 return false;

 } catch (Exception e) {
 System.out.println(e);
 return false;
 }

 // Testing that replaced node is the predecesor
 try {
 PasswordStorage tree = new PasswordStorage(Attribute.OCCURRENCE);

 // insert passwords
 Password pwd1 = new Password("password1", 25);
 Password pwd2 = new Password("password2", 20);
 Password pwd3 = new Password("password3", 30);
 tree.addPassword(pwd1);
 tree.addPassword(pwd2);
 tree.addPassword(pwd3);

 tree.removePassword(pwd1);
 PasswordNode root = tree.root;
 if (!root.getPassword().equals(pwd2))
 return false;

 } catch (Exception e) {
 return false;
 }
 return true;
 }

 public static void main(String[] args) {
 runAllTests();
 }

 public static boolean runAllTests() {
 boolean compareToPassed = testPasswordCompareTo();
 boolean nodeStatusPassed = testNodeStatusMethods();
 boolean basicMethodsPassed = testBasicPasswordStorageMethods();
 boolean toStringPassed = testToString();
 boolean isValidBSTPassed = testIsValidBST();
 boolean lookupPassed = testLookup();
 boolean addPasswordPassed = testAddPassword();
 boolean removePasswordPassed = testRemovePassword();

 System.out.println("Password compareTo: " + (compareToPassed ? "PASS" : "FAIL"));
 System.out.println("PasswordNode Status Methods: " + (nodeStatusPassed ? "PASS" : "FAIL"));
 System.out.println("PasswordStorage Basic Methods: " + (basicMethodsPassed ? "PASS" : "FAIL"));
 System.out.println("PasswordStorage toString: " + (toStringPassed ? "PASS" : "FAIL"));
 System.out.println("PasswordStorage isValidBST: " + (isValidBSTPassed ? "PASS" : "FAIL"));
 System.out.println("PasswordStorage lookup: " + (lookupPassed ? "PASS" : "FAIL"));
 System.out.println("PasswordStorage addPassword: " + (addPasswordPassed ? "PASS" : "FAIL"));
 System.out.println("PasswordStorage removePassword: " + (removePasswordPassed ? "PASS" : "FAIL"));

 // AND ANY OTHER ADDITIONAL TEST METHODS YOU MAY WANT TO WRITE!

 return compareToPassed && nodeStatusPassed && basicMethodsPassed && toStringPassed
 && isValidBSTPassed && lookupPassed && addPasswordPassed && removePasswordPassed;
 }

}
