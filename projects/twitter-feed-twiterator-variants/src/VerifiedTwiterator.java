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
 * This is an iterator that moves through tweets in reverse chronological order by verified users only
 */
public class VerifiedTwiterator extends Object implements Iterator<Tweet> {

 // The TweetNode containing the next tweet to be returned in the iteration
 private TweetNode next;

 /**
 * Constructs a new twiterator at the given starting node
 *
 * @param startNode - the node to begin the iteration at
 */
 // Constructor for the VerifiedTwiterator class which initializes the startNode
 // and sets the next verified tweet node as the next element to be returned.
 public VerifiedTwiterator(TweetNode startNode) {
 TweetNode currNode = startNode;
 while (currNode != null) {
 if (currNode.getTweet().isUserVerified()) {
 next = currNode;
 break;
 }
 currNode = currNode.getNext();
 }
 }

 /**
 * Checks whether there is a next tweet to return
 *
 * @return true if there is a next tweet, false if the value of next is null
 */
 public boolean hasNext() {
 if (next == null) {
 return false;
 }
 // If we're on the last element, skip it and return false
 if (next.getNext().getTweet() == null) {
 next = null;
 return false;
 }
 return true;
 }

 /**
 * Returns the next tweet in the iteration if one exists, and advances next to the next tweet
 * by a verified user
 *
 * @throws NoSuchElementException - if there is not a next tweet to return
 */
 public Tweet next() throws NoSuchElementException {

 // Keep track of the last tweet with is verified greater than or equal to the threshold.

 if (hasNext() == false) {
 throw new NoSuchElementException("This tweet does not have any next tweet.");
 }
 // Loop through the next tweets until a tweet which a verified greater than or equal to the threshold is found.
 TweetNode currNode = next;
 while (next != null && !next.getTweet().isUserVerified()) {
 next = next.getNext();
 }
 Tweet temp = currNode.getTweet();

 // returns the next verified tweet
 return temp;
 }
}

