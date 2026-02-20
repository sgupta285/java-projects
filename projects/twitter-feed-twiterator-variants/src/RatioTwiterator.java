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
 * This is an iterator that moves through tweets in reverse chronological order by high like ratio only
 */
public class RatioTwiterator extends Object implements Iterator<Tweet> {

 // The TweetNode containing the next tweet to be returned in the iteration
 private TweetNode next;

 // The minimum threshold value for the ratio of likes to total engagement
 private final double THRESHOLD;

 /**
 * Constructs a new twiterator at the given starting node
 *
 * @param startNode - the node to begin the iteration at
 * @param threshold - the minimum threshold value for the ratio of likes to total engagement, assumed
 * to be between 0.0 and 1.0 thanks to range checking in Timeline
 */
 // Constructor for RatioTwiterator class that takes a startNode and a threshold value
 public RatioTwiterator(TweetNode startNode, double threshold) {
 THRESHOLD = threshold;
 TweetNode currentNode = startNode;
 // Loop through the nodes starting from the startNode until a tweet with
 // likesRatio greater than or equal to THRESHOLD is found
 while (currentNode != null) {
 if (currentNode.getTweet().getLikesRatio() >= THRESHOLD) {
 next = currentNode;
 break;
 }
 currentNode = currentNode.getNext();
 }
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
 * Returns the next tweet in the iteration if one exists, and advances next to the next tweet with a
 * likes ratio in excess of the given threshold
 */
 public Tweet next() {
 if (!hasNext()) {
 throw new NoSuchElementException();
 }
 // Keep track of the last tweet with a likes ratio greater than or equal to the threshold.

 TweetNode lastValidTweet = null;

 // Loop through the next tweets until a tweet with a likes ratio greater than or equal to the threshold is found.
 while (next != null && next.getTweet().getLikesRatio() < THRESHOLD) {
 next = next.getNext();
 }
 // If we've found a tweet with a likes ratio greater than or equal to the threshold, return it.
 if (next != null) {
 lastValidTweet = next;
 next = next.getNext();
 return lastValidTweet.getTweet();
 }
 // If we've reached the end of the iterator without finding a valid tweet, throw an exception.
 throw new NoSuchElementException();
 }
}

