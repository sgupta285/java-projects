//////////////// FILE HEADER (INCLUDE IN EVERY FILE) //////////////////////////
//
// Title: PO7
// Course: Spring 2023
//
// Author: Srijan Gupta
// Email: sgupta285@wisc.edu
// Lecturer: Hobbes Legault
//
//////////////////// PAIR PROGRAMMERS COMPLETE THIS SECTION ///////////////////
//
// Partner Name: NONE
// Partner Email: NONE
// Partner Lecturer's Name: - None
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

public class RatioTwiterator implements Iterator<Tweet> {
 private TweetNode next;
 private final double THRESHOLD;

 public RatioTwiterator(TweetNode startNode, double threshold) {
 THRESHOLD = threshold;
 while (startNode != null && startNode.getTweet().getLikesRatio() < THRESHOLD) {
 startNode = startNode.getNext();
 }
 next = startNode;
 }

 @Override
 public boolean hasNext() {
 if (next != null) {
 return true;
 }
 return false;
 }

 @Override
 public Tweet next() throws NoSuchElementException {

 if (hasNext() == false) {
 throw new NoSuchElementException("This tweet does not have any next tweet.");
 }
 TweetNode currentNode = next;
 while (next != null && next.getTweet().getLikesRatio() < THRESHOLD) {
 next = next.getNext();
 }
 Tweet temp = currentNode.getTweet();
 return temp;
 }
}