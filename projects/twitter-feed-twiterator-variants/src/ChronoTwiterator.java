//////////////// FILE HEADER (INCLUDE IN EVERY FILE) //////////////////////////
//
// Title: P07
// Course: Spring 2023
// Author: Srijan Gupta
// Email: sgupta285@wisc.edu
// Lecturer: Hobbs Legault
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
// Persons: NONE
// Online Sources: NONE
//
///////////////////////////////////////////////////////////////////////////////
import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * This is an iterator that moves through tweets in reverse chronological order
 */
public class ChronoTwiterator extends Object implements Iterator<Tweet> {

 // The TweetNode containing the next tweet to be returned in the iteration
 private TweetNode next;

 /**
 * Constructs a new twiterator at the given starting node
 *
 * @param startNode - the node to begin the iteration at
 */
 public ChronoTwiterator(TweetNode startNode) {
 next = startNode;
 }

 /**
 * Checks whether there is a next tweet to return
 *
 * @return true if there is a next tweet, false if the value of next is null
 */
 public boolean hasNext() {
 return next != null;
 }

 /**
 * Returns the next tweet in the iteration if one exists, and advances next to the next tweet
 */
 public Tweet next() {
 if (!hasNext()) {
 throw new NoSuchElementException("No more elements");
 }

 TweetNode currNode = next;
 next = currNode.getNext();

 return currNode.getTweet();
 }
}
