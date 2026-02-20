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

public class BottleFactoryTester extends Object{

 /*
 * This is the main method to run the tester class.
 *
 * @param args - list of input arguments, if any
 */
 public static void main(String[] args) {
 System.out.println("bottleTester: " + (bottleTester() ? "passed" : "failed"));
 System.out.println("linkedBottleQueueTester: " + (linkedBottleQueueTester() ? "passed" : "failed"));
 System.out.println("bottleQueueIteratorTester: " + (bottleQueueIteratorTester() ? "passed" : "failed"));
 System.out.println("CircularBottleQueueTester: " + (circularBottleQueueTester() ? "passed" : "failed"));

 boolean runAllTests = bottleTester() && bottleQueueIteratorTester() && circularBottleQueueTester()
 && linkedBottleQueueTester();
 System.out.println("runAllTests: " + ((runAllTests) ? "passed" : "failed"));
 }

 /*
 * This method ensures the correctness of the constructor and methods defined in the Bottle class.
 *
 * @return true if the tester verifies correct functionality, false if at least one bug is detected
 */

 public static boolean bottleTester() {
 String color = "yellow";
 Bottle bottle1 = new Bottle(color);

 String color2 = "green";
 Bottle bottle2 = new Bottle(color2);
 bottle2.fillBottle();
 bottle2.sealBottle();

 // testing the bottle constructor
 if (!color.equals("yellow")) {
 return false;
 }
 if (bottle1.isFilled() || bottle1.isCapped()) {
 return false;
 }

 // testing the method toString()
 if (!bottle1.toString().equals("SN1" + color + ":Empty:Open")) {
 return false;
 }
 if (!bottle2.toString().equals("SN2" + color2 + ":Filled:Capped")) {
 return false;
 }

 // here, the equals() method is getting tested
 if (bottle1.equals(bottle2)) {
 return false;
 }

 return true;
 }

 public static boolean linkedBottleQueueTester() {

 try {
 Bottle bottle1 = new Bottle("green");
 Bottle bottle2 = new Bottle("yellow");
 Bottle bottle3 = new Bottle("violet");
 try {
 LinkedBottleQueue queue = new LinkedBottleQueue(-1); // testing LinkedBottleQueue constructor
 return false;
 }catch(IllegalArgumentException e) {
 //Exception to be catched
 }

 LinkedBottleQueue queue = new LinkedBottleQueue(5);
 // test isEmpty on empty queue
 if (!queue.isEmpty()) {
 return false;
 }

 // testing implementation of QueueADT interface PARTIALLY FULL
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

 // testing implementation of QueueADT interface FULL
 queue.enqueue(new Bottle("violet"));
 queue.enqueue(new Bottle("violet"));
 queue.enqueue(new Bottle("pink"));
 if (!queue.isFull()) {
 return false;
 }
 queue.dequeue();
 if (queue.size() != 4) {
 return false;
 }
 LinkedBottleQueue copy = (LinkedBottleQueue)queue.copy();
 // checking for deep copy
 if (queue.peek() != copy.peek()) { // check for deep copy
 return false;
 }
 // checking for copy of same elements s
 if (!queue.dequeue().equals(copy.dequeue())) { // check for copy of same elements
 return false;
 }
 // checking for copy of same elements s
 if (!queue.dequeue().equals(copy.dequeue())) { // check for copy of same elements
 return false;
 }
 // checking for copy of same elements s
 if (!queue.dequeue().equals(copy.dequeue())) { // check for copy of same elements
 return false;
 }
 }
 catch (Exception e) {
 return false;
 }
 return true;
 }

 /**
 This method tests the functionality of the BottleQueueIterator class.
 It creates a LinkedBottleQueue and adds bottles to it. Then it creates an iterator and uses it to iterate over the queue.
 @return true if all tests pass, false otherwise
 */
 public static boolean bottleQueueIteratorTester() {
 // Create two bottles
 Bottle bottle1 = new Bottle("yellow");
 Bottle bottle2 = new Bottle("green");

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
 public static boolean circularBottleQueueTester() {

 try {
 Bottle bottle1 = new Bottle("green");
 Bottle bottle2 = new Bottle("yellow");
 Bottle bottle3 = new Bottle("violet");
 try {
 CircularBottleQueue queue = new CircularBottleQueue(-1); // testing LinkedBottleQueue constructor
 return false;
 }catch(IllegalArgumentException e) {
 //Exception to be catched
 }

 CircularBottleQueue queue = new CircularBottleQueue(5);
 // test isEmpty on empty queue
 if (!queue.isEmpty()) {
 return false;
 }

 // testing implementation of QueueADT interface PARTIALLY FULL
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

 // testing implementation of QueueADT interface FULL
 queue.enqueue(new Bottle("violet"));
 queue.enqueue(new Bottle("violet"));
 queue.enqueue(new Bottle("pink"));
 if (!queue.isFull()) {
 return false;
 }
 queue.dequeue();
 if (queue.size() != 4) {
 return false;
 }
 CircularBottleQueue copy = (CircularBottleQueue)queue.copy();
 // checking for deep copy
 if (queue.peek() != copy.peek()) { // check for deep copy
 return false;
 }
 // checking for copy of same elements s
 if (!queue.dequeue().equals(copy.dequeue())) { // check for copy of same elements
 return false;
 }
 // checking for copy of same elements s
 if (!queue.dequeue().equals(copy.dequeue())) { // check for copy of same elements
 return false;
 }
 // checking for copy of same elements s
 if (!queue.dequeue().equals(copy.dequeue())) { // check for copy of same elements
 return false;
 }
 }
 catch (Exception e) {
 return false;
 }
 return true;
 }
}