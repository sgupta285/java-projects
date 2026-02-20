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
public class TweetNode extends Object {
 private TweetNode nextTweet; // The next TweetNode in this linked list
 private Tweet tweet; // The tweet contained in this node

 public TweetNode(Tweet tweet) {
 this.tweet = tweet;
 this.nextTweet = null;
 }

 public TweetNode(Tweet tweet, TweetNode next) {
 this.tweet = tweet;
 this.nextTweet = next;
 }

 public Tweet getTweet() {
 return this.tweet;
 }

 public TweetNode getNext() {
 return this.nextTweet;
 }

 public void setNext(TweetNode next) {
 this.nextTweet = next;
 }
}
