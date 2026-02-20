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

import java.util.Iterator;
import java.util.NoSuchElementException;

public class CircularBottleQueue extends Object implements QueueADT<Bottle>, Iterable<Bottle> {

 private Bottle[] bottles; //bottle array
 private int front; // the bottle that has been added at the earliest
 private int back; // new bottle added
 private int size; // bottle number

 /**
 * Constructs a CircularBottleQueue object, initializing its data fields
 *
 * @param capacity defining the number of bottles the queue can hold
 * @throws IllegalArgumentException when capacity is not positive
 */
 public CircularBottleQueue(int capacity) throws IllegalArgumentException {
 // If the given capacity is negative, throw an IllegalArgumentException with the message "Capacity is negative".
 if (capacity < 0) {
 throw new IllegalArgumentException("Capacity is negative");
 }

 this.bottles = new Bottle[capacity];
 // Initialize the front and back indices to -1, indicating that the queue is empty.
 this.front = -1;
 this.back = -1;
 // Initialize the size of the queue to 0.
 this.size = 0;
 }

 /**
 * Returns an iterator to traverse the queue
 *
 * @return An Iterator instance to traverse a deep copy of this CircularBottleQueue
 */
 @Override
 public Iterator<Bottle> iterator() {
 return new BottleQueueIterator(copy());
 }

 /**
 * Removes and returns the first element of type Bottle in the queue.
 *
 * @return the first Bottle object in the queue.
 * @throws NoSuchElementException when the queue is empty.
 */
 @Override
 /**
 * Removes and returns the first element from the front of the queue.
 * Throws a NoSuchElementException with the message "Queue is empty, nothing to remove" if the queue is empty.
 *
 * @return the removed element
 */
 public Bottle dequeue() {
 if (isEmpty()) {
 throw new NoSuchElementException("Queue is empty, nothing to remove");
 }
 // Remove the first element from the front of the queue and store it in a temporary variable.
 Bottle firstBottle = bottles[front];
 bottles[front] = null;
 // If there is only one element in the queue, reset the front and back indices to -1 to indicate an empty queue.
 if (front == back) {
 back = -1;
 front = -1;
 } else {
 // Otherwise, set the front index to the next available position in the circular array using modulo arithmetic.
 front = (front + 1) % bottles.length;
 }
 // Decrease the size of the queue by 1 and return the removed element.
 size--;
 return firstBottle;
 }

 /**
 * Adds a new element of type Bottle to the end of the queue.
 *
 * @param bottle the Bottle object to be added to the queue.
 * @throws IllegalStateException when the queue is full.
 * @throws NullPointerException when the bottle to add is null.
 */
 @Override
 public void enqueue(Bottle bottle) {
 // Throw a NullPointerException with the message "Bottle is null" if the bottle parameter is null.
 if (bottle == null) {
 throw new NullPointerException("Bottle is null");
 }
 // Throw an IllegalStateException with the message "The queue has reached its capacity" if the queue is full.
 if (isFull()) {
 throw new IllegalStateException("The queue has reached its capacity");
 }
 // If the queue is empty, set the front and back indices to 0.
 if (isEmpty()) {
 back = 0;
 front = 0;
 } else {
 // Otherwise, set the back index to the next available position in the circular array using modulo arithmetic.
 back = (back + 1) % bottles.length;
 }
 // Add the new element to the back of the queue and increase the size of the queue by 1.
 bottles[back] = bottle;
 size++;
 }


 /**
 * Returns the first bottle in the queue without removing it
 *
 * @return Top/First bottle in the queue
 */
 @Override
 public Bottle peek() {
 //Throw a NoSuchElementException with the message "Queue is empty" if the queue is empty.
 if (isEmpty()) {
 throw new NoSuchElementException("Queue is empty");
 }
 //// Return the first element of the queue without removing it.
 return bottles[front];
 }

 /**
 * Returns the number of bottles in the queue
 *
 * @return size of the queue
 */
 @Override
 public int size() {
 return this.size;
 }

 /**
 * Checks and returns true if the queue is full
 *
 * @return true is the queue is full
 */
 @Override
 public boolean isFull() {
 return size == bottles.length;
 }

 /**
 * Checks and returns true if the queue is empty
 *
 * @return true if the queue is empty
 */

 @Override
 public boolean isEmpty() {
 return size == 0;
 }

 /**
 * Returns a string representation of the queue from the front to its back
 * with the string representation of each Bottle in a separate line
 *
 * @return String in expected format, empty string when queue is empty
 */
 @Override
 public String toString() {
 String expectedString = "";
 // Loop through all the Bottle objects in the queue using an enhanced for loop
 // and append their string representation to the expectedString variable.
 for (Bottle bottle : this) {
 expectedString += bottle.toString() + "\n";
 }
 // Return the expectedString variable with leading and trailing white spaces removed.
 return expectedString.trim();
 }

 /**
 * Returns a deep copy of this Queue
 *
 * @return a deep copy of the queue
 */
 @Override
 public QueueADT<Bottle> copy() {
 // Create a new instance of CircularBottleQueue
 // with the same capacity as the current queue
 QueueADT<Bottle> newQueue = new CircularBottleQueue(bottles.length);

 // Iterate through the queue, starting at the front index and stopping before the back index
 int currentIndex = front;
 while (currentIndex != back) {
 Bottle currentBottle = bottles[currentIndex];
 // Throw a NullPointerException with the message "Bottle is null" if any element in the queue is null
 if (currentBottle == null) {
 throw new NullPointerException("Bottle is null");
 }
 newQueue.enqueue(currentBottle);
 currentIndex = (currentIndex + 1) % bottles.length;
 }
 // Add the last bottle to the new queue
 newQueue.enqueue(bottles[currentIndex]);

 // Return the new queue, which is a deep copy of the original queue
 return newQueue;
 }

}

