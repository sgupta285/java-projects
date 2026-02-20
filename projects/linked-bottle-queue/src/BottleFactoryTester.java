//////////////// FILE HEADER (INCLUDE IN EVERY FILE) //////////////////////////
//
// Title: PO8
// Course: Spring 2023
//
// Author: Srijan Gupta
// Email: sgupta285@wisc.edu
// Lecturer: Hobbs Legualt
//
///////////////////////// ALWAYS CREDIT OUTSIDE HELP //////////////////////////
// Persons: NONE
// Online Sources: NONE
///////////////////////////////////////////////////////////////////////////////

/**
 * This utility class implements tester methods to check the correctness of the implementation of
 * classes defined in p08 Bottle Factory program.
 *
 */
public class BottleFactoryTester extends Object {

 /**
 * Ensures the correctness of the constructor and methods defined in the Bottle class
 *
 * @return true if the tester verifies a correct functionality and false if at least one bug is
 * detected
 */
 public static boolean bottleTester() {
 String color = "blue";
 Bottle bottle1 = new Bottle(color);

 String color2 = "red";
 Bottle bottle2 = new Bottle(color2);
 bottle2.fillBottle();
 bottle2.sealBottle();

 // Testing the bottle constructor
 if (!color.equals("blue")) {
 return false;
 }
 if (bottle1.isFilled() || bottle1.isCapped()) {
 return false;
 }

 // Testing the method toString()
 if (!bottle1.toString().equals("SN1" + color + ":Empty:Open")) {
 return false;
 }
 if (!bottle2.toString().equals("SN2" + color2 + ":Filled:Capped")) {
 return false;
 }

 // Testing the equals() method
 if (bottle1.equals(bottle2)) {
 return false;
 }

 return true;
 // All tests pass
 }


 /**
 * Ensures the correctness of the constructor and methods defined in the LinkedBottleQueue class
 *
 * @return true if the tester verifies a correct functionality and false if at least one bug is
 * detected
 */
 public static boolean linkedBottleQueueTester() {
 try {
 String color1 = "blue";
 Bottle bottle1 = new Bottle(color1);
 String color2 = "red";
 Bottle bottle2 = new Bottle(color2);
 String color3 = "green";
 Bottle bottle3 = new Bottle(color3);

 try {
 LinkedBottleQueue queue = new LinkedBottleQueue(-1);
 // Testing LinkedBottleQueue constructor with an invalid capacity
 return false;
 } catch (IllegalArgumentException e) {
 // Exception to be caught
 }

 LinkedBottleQueue queue = new LinkedBottleQueue(5);
 // Test isEmpty on an empty queue
 if (!queue.isEmpty()) {
 return false;
 }

 // Testing implementation of QueueADT interface for a partially filled queue
 queue.enqueue(bottle1);
 queue.enqueue(bottle2);
 queue.enqueue(bottle3);
 if (queue.size() != 3) {
 return false;
 }
 if (queue.isFull()) {
 return false;
 }
 if (!queue.peek().equals(bottle1)) {
 return false;
 }
 queue.dequeue();
 if (queue.size() != 2) {
 return false;
 }

 // Testing implementation of QueueADT interface for a full queue
 queue.enqueue(new Bottle("yellow"));
 queue.enqueue(new Bottle("orange"));
 queue.enqueue(new Bottle("purple"));
 if (!queue.isFull()) {
 return false;
 }
 queue.dequeue();
 if (queue.size() != 4) {
 return false;
 }
 LinkedBottleQueue copy = (LinkedBottleQueue) queue.copy();
 // Checking for deep copy
 if (queue.peek() != copy.peek()) { // Check for deep copy
 return false;
 }
 // Checking for copy of the same elements
 if (!queue.dequeue().equals(copy.dequeue())) {
 return false;
 }
 if (!queue.dequeue().equals(copy.dequeue())) {
 return false;
 }
 if (!queue.dequeue().equals(copy.dequeue())) {
 return false;
 }
 } catch (Exception e) {
 return false;
 }
 return true;
 }


 /**
 * Ensures the correctness of the constructor and methods defined in the BottleQueueIterator class
 *
 * @return true if the tester verifies a correct functionality and false if at least one bug is
 * detected
 */
 public static boolean bottleQueueIteratorTester() {
 // Create two bottles
 Bottle bottle1 = new Bottle("blue");
 Bottle bottle2 = new Bottle("red");

 // Create a LinkedBottleQueue and add the bottles to it
 LinkedBottleQueue queue = new LinkedBottleQueue(5);
 queue.enqueue(bottle1);
 queue.enqueue(bottle2);

 // Create a BottleQueueIterator and test its functionality
 BottleQueueIterator iterator = new BottleQueueIterator(queue);

 // Test hasNext() and next() methods
 if (!iterator.hasNext()) {
 return false;
 }
 if (!iterator.next().equals(bottle1)) {
 return false;
 }
 if (!iterator.hasNext()) {
 return false;
 }
 if (!iterator.next().equals(bottle2)) {
 return false;
 }
 if (iterator.hasNext()) {
 return false;
 }

 // All tests pass
 return true;
 }

 /**
 * Ensures the correctness of the constructor and methods defined in the CircularBottleQueue class
 *
 * @return true if the tester verifies a correct functionality and false if at least one bug is
 * detected
 */
 public static boolean circularBottleQueueTester() {
 try {
 // Create bottles with different colors
 Bottle bottle1 = new Bottle("blue");
 Bottle bottle2 = new Bottle("orange");
 Bottle bottle3 = new Bottle("purple");

 try {
 CircularBottleQueue queue = new CircularBottleQueue(-1);
 // testing CircularBottleQueue constructor
 return false;
 } catch (IllegalArgumentException e) {
 // Exception to be caught
 }

 // Create a CircularBottleQueue with a capacity of 5
 CircularBottleQueue queue = new CircularBottleQueue(5);

 // Test isEmpty on an empty queue
 if (!queue.isEmpty()) {
 return false;
 }

 // Enqueue bottles and test the size
 queue.enqueue(bottle1);
 queue.enqueue(bottle2);
 queue.enqueue(bottle3);
 if (queue.size() != 3) {
 return false;
 }

 // Test isFull and peek methods
 if (queue.isFull()) {
 return false;
 }
 if (!queue.peek().equals(bottle1)) {
 return false;
 }

 // Dequeue a bottle and test the size
 queue.dequeue();
 if (queue.size() != 2) {
 return false;
 }

 // Enqueue more bottles to fill the queue
 queue.enqueue(new Bottle("yellow"));
 queue.enqueue(new Bottle("orange"));
 queue.enqueue(new Bottle("purple"));

 // Test isFull and size methods
 if (!queue.isFull()) {
 return false;
 }
 if (queue.size() != 5) {
 return false;
 }

 // Create a copy of the queue
 CircularBottleQueue copy = (CircularBottleQueue) queue.copy();

 // Check for deep copy by comparing the first bottle
 if (queue.peek() != copy.peek()) {
 return false;
 }

 // Dequeue and compare elements of the original and copied queue
 while (!queue.isEmpty()) {
 if (!queue.dequeue().equals(copy.dequeue())) {
 return false;
 }
 }
 } catch (Exception e) {
 return false;
 }

 // All tests pass
 return true;
 }

 /**
 * Runs all the tester methods defined in this class.
 *
 * @return true if no bugs are detected.
 */
 public static boolean runAllTests() {
 boolean bottleTesterResult = bottleTester();
 boolean bottleQueueIteratorResult = bottleQueueIteratorTester();
 boolean linkedBottleQueueResult = linkedBottleQueueTester();
 boolean circularBottleQueueResult = circularBottleQueueTester();

 System.out.println("bottleTester: " + (bottleTesterResult ? "Pass" : "Failed!"));
 System.out.println("bottleQueueIterator: " + (bottleQueueIteratorResult ? "Pass" : "Failed!"));
 System.out.println("linkedBottleQueueTester: " + (linkedBottleQueueResult ? "Pass" : "Failed!"));
 System.out.println("circularBottleQueueTester: " + (circularBottleQueueResult ? "Pass" : "Failed!"));

 return bottleTesterResult && bottleQueueIteratorResult && linkedBottleQueueResult && circularBottleQueueResult;
 }


 /**
 * Main method to run this tester class.
 *
 * @param args list of input arguments if any
 */
 public static void main(String[] args) {
 System.out.println("runAllTests: " + (runAllTests() ? "Pass" : "Failed!"));
 }
}