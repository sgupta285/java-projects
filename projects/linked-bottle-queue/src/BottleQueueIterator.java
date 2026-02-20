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

public class BottleQueueIterator extends Object implements Iterator<Bottle> {
 private QueueADT<Bottle> bottleQueue;// indicates the bottles to be iterated over in the queue

 /**
 * Initializes the instance fields.
 *
 * @param queue
 * @throws IllegalArgumentException
 */

 public BottleQueueIterator(QueueADT<Bottle> queue) throws IllegalArgumentException {
 if (queue == null) {
 throw new IllegalArgumentException("Input is null");
 }
 this.bottleQueue = queue.copy();
 }

 /**
 * @return true if there is the iteration is not yet exhausted
 */
 @Override
 public boolean hasNext() {
 return !bottleQueue.isEmpty();
 }

 /**
 * @return Bottle The next bottle in the iteration
 */
 @Override
 public Bottle next() {
 if (!hasNext()) {
 throw new NoSuchElementException("no more elements are present");
 }
 return bottleQueue.dequeue();
 }
}
