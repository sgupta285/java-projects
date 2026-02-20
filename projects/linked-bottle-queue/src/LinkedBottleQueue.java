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

import org.w3c.dom.Node;

import java.util.Iterator;
import java.util.ListIterator;
import java.util.NoSuchElementException;

public class LinkedBottleQueue implements QueueADT<Bottle>, Iterable<Bottle> {
 //starting of the bottle in the linked list.
 private LinkedNode<Bottle> front;
 // the ending of the bottle in the linked list.
 private LinkedNode<Bottle> back;
 // no. of bottles.
 private int size;
 //max no. of bottles
 private int capacity;


 public LinkedBottleQueue(int capacity) {
 if (capacity < 0) {
 throw new IllegalArgumentException("invalid capacity");
 }
 this.capacity = capacity;// assign the given capacity to the instance variable
 this.front = null;// set front to null
 this.back = null;// set back to null
 this.size = 0;//set size to 0
 }

 /**
 * @return Returns a string representation of the queue from the front to its back with
 * the string representation of each Bottle in a separate line.
 */
 @Override
 public String toString() {
 String s = "";
 for (Bottle bottle : this) {
 s += bottle.toString() + "\n";
 }
 return s.trim();
 }

 /**
 * @return Returns the first bottle in the queue without removing it
 */
 public Bottle peek() {// method to return the first bottle in the queue without removing it
 if (isEmpty()) {
 throw new NoSuchElementException("the queue is empty");
 }
 return front.getData();
 }

 /**
 * @return Checks and returns true if the queue is empty
 */
 public boolean isEmpty() {
 return front == null;
 }// return true if the front node is null, indicating an empty queue

 /**
 * @return Checks and returns true if the queue is full
 */
 public boolean isFull() {
 return size == capacity;
 }
 /**
 * @return Removes and returns the first bottle in the queue
 */
 /**
 * Removes and returns the first bottle in the queue
 *
 * @return The first bottle in the queue
 * @throws NoSuchElementException If the queue is empty
 */
 public Bottle dequeue() {
 if (isEmpty()) {
 throw new NoSuchElementException("Queue is empty, nothing to remove");
 }
 Bottle toReturn = front.getData();
 if (size == 1) {
 front = null;
 back = null;
 } else {
 front = front.getNext();
 }
 size--;
 return toReturn;
 }


 /**
 * @return Add a bottle to the end of the queue
 */
 public void enqueue(Bottle bottle) {

 if (isFull()) {
 throw new IllegalStateException("The queue is full");
 }
 if (bottle == null) {
 throw new NullPointerException("Bottle is null");
 }
 //Create a new LinkedNode with the given bottle
 LinkedNode newNode = new LinkedNode(bottle);
 if (isEmpty()) {
 front = newNode;
 }
 // If the queue is not empty, add the new node to the end (back) of the queue
 else {
 back.setNext(newNode);
 }
 //Update the back pointer to the new node, and increment the size of the queue
 back = newNode;
 size++;


 }

 /**
 * @return Returns the number of bottles in the queue
 */
 public int size() { // Returns the current size of the queue
 return this.size;
 }

 public Iterator<Bottle> iterator() { //Returns a new iterator for the queue

 return new BottleQueueIterator(this);
 }

 /**
 * Creates a copy of the queue.
 *
 * @return a new instance of a queue containing the same elements as this queue.
 */
 public QueueADT<Bottle> copy() {
 QueueADT<Bottle> copiedQueue = new LinkedBottleQueue(capacity); // create new
 // LinkedBottleQueue for copying elements

 LinkedNode<Bottle> currentNode = front; // initialize a node to keep track of current position
 int elementsCopied = 0; // initialize a count of copied elements

 // loop through linked list and enqueue each element in the copied queue
 while (elementsCopied < size) {
 copiedQueue.enqueue(currentNode.getData());
 currentNode = currentNode.getNext();
 elementsCopied++;
 }
 return copiedQueue;
 }

}



