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
import java.util.ArrayList;

/**
 * This class models a reverse-chronological Twitter feed using a singly-linked list
 */
public class TwitterFeed extends Object implements ListADT<Tweet>, Iterable<Tweet> {

 // The node containing the most recent tweet
 private TweetNode head;

 // The node containing the oldest tweet
 private TweetNode tail;

 // The number of tweets in this linked list
 private int size;

 // The iteration mode for the timeline display
 private TimelineMode mode;

 // The ratio of likes to total engagement that we want to see
 private static double ratio;

 /**
 * creates an empty TwitterFeed by setting all data fields to their default values, and the timeline
 * mode to CHRONOLOGICAL
 */
 public TwitterFeed() {
 head = null;
 tail = null;
 this.mode = TimelineMode.CHRONOLOGICAL;
 size = 0;
 }

 /**
 * Accessor for the size of the feed
 *
 * @return the number of TweetNodes in this TwitterFeed
 */
 @Override
 public int size() {
 return size;
 }

 /**
 * Determines whether this feed is empty
 *
 * @return true if there are NO TweetNodes in this TwitterFeed, false otherwise
 */
 @Override
 public boolean isEmpty() {
 return head==null && tail ==null && size== 0;
 }

 /**
 * Determines whether a given Tweet is present in the TwitterFeed
 *
 * @param findObject - the Tweet to search for
 * @return true if the Tweet is present, false otherwise
 */
 @Override
 public boolean contains(Tweet findObject) {
 for (TweetNode currNode = head; currNode != null; currNode = currNode.getNext()) {
 if (currNode.getTweet().equals(findObject)) {
 return true;
 }
 }
 return false;
 }

 /**
 * Accessor method for the index of a given Tweet in the TwitterFeed
 *
 * @param findObject - the Tweet to search for
 * @return the index of the Tweet in the TwitterFeed if present, -1 if not
 */
 @Override
 public int indexOf(Tweet findObject) {
 int currIndex = 0;
 // Traverse the linked list from the head to tail
 for (TweetNode currNode = head; currNode != null; currNode = currNode.getNext()) {
 if (currNode.getTweet().equals(findObject)) {
 return currIndex;
 }
 currIndex++;
 }
 return -1;
 }

 /**
 * Accessor method for the Tweet at a given index
 *
 * @param index - the index of the Tweet in question
 * @return the Tweet object at that index
 * @throws IndexOutOfBoundsException - if the index is negative or greater than the largest
 * index of the TwitterFeed
 */

 @Override
 public Tweet get(int index) throws IndexOutOfBoundsException {
 if (index < 0 || index >= size) { //fix the condition here
 throw new IndexOutOfBoundsException();
 }
 // Traverse the list until we reach the desired index
 TweetNode currNode = head;
 for (int i = 0; i < index; i++) {
 currNode = currNode.getNext();
 }
 return currNode.getTweet();
 }


 /**
 * Accessor method for the first Tweet in the TwitterFeed
 *
 * @return the Tweet object at the head of the linked list
 * @throws NoSuchElementException - if the TwitterFeed is empty
 */
 public Tweet getHead() throws NoSuchElementException {
 if (isEmpty()) {
 throw new NoSuchElementException();
 }
 return head.getTweet();
 }

 /**
 * Accessor method for the last Tweet in the TwitterFeed
 *
 * @return the Tweet object at the tail of the linked list
 * @throws NoSuchElementException - if the TwitterFeed is empty
 */
 public Tweet getTail() throws NoSuchElementException {
 if (isEmpty()) {
 throw new NoSuchElementException();
 }
 return tail.getTweet();
 }

 /**
 * Adds the given Tweet to the tail of the linked list
 *
 * @param newTweet - the Tweet to add
 */
 @Override
 public void addLast(Tweet newTweet) {
 TweetNode newNode = new TweetNode(newTweet);

 if (isEmpty()) {
 // If the list is empty, the new tweet becomes the head and tail
 head = newNode;
 } else {
 TweetNode lastNode = head;
 while (lastNode.getNext() != null) {
 lastNode = lastNode.getNext();
 }
 // Set the next node of the current last node to the new tweet
 lastNode.setNext(newNode);
 }
 tail = newNode;
 size++;
 }

 /**
 * Adds the given Tweet to the head of the linked list
 *
 * @param newObject - the Tweet to add
 */
 @Override
 public void addFirst(Tweet newObject) {
 TweetNode newNode = new TweetNode(newObject);

 if (isEmpty()) {
 this.head = newNode;
 this.tail = newNode;
 } else {
 // set the new node to be the head, and its next to the old head
 newNode.setNext(head);
 head = newNode;
 }
 // increment the size of the timeline
 size++;
 }

 /**
 * Adds the given Tweet to a specified position in the linked list
 *
 * @param index - the position at which to add the new Tweet
 * @param newObject - the Tweet to add
 */
 @Override
 public void add(int index, Tweet newObject) {
 if (index < 0 || index > size) {
 throw new IndexOutOfBoundsException("Invalid Index");
 }
 // If adding to the front of the list
 if (index == 0) {
 head = new TweetNode(newObject, head);
 if (size == 0) {
 tail = head;
 }
 } else {
 // Get the node before the desired index
 TweetNode currNode = getNodeAtIndex(index - 1);
 // Create the new node to insert
 TweetNode newNode = new TweetNode(newObject, currNode.getNext());
 // Set the next node of the previous node to the new node
 currNode.setNext(newNode);
 // If inserting at the end of the list, set the tail to the new node
 if (index == size) {
 tail = newNode;
 }
 }
 size++;
 }


 private TweetNode getNodeAtIndex(int index) {
 if (index < 0 || index >= size) {
 throw new IndexOutOfBoundsException("Invalid Index");
 }

 TweetNode currNode = head;
 for (int i = 0; i < index; i++) {
 currNode = currNode.getNext();
 }

 return currNode;
 }


 /**
 * Removes and returns the Tweet at the given index
 *
 * @param index - the position of the Tweet to remove
 * @return the Tweet object that was removed from the list
 * @throws IndexOutOfBoundsException - if the index is negative or greater than the largest index
 * currently present in the linked list
 */
 @Override
 public Tweet delete(int index) throws IndexOutOfBoundsException {
 if (index < 0 || index >= size) {
 throw new IndexOutOfBoundsException("Invalid Index");
 }
 // Handle case where list has only one node
 TweetNode currNode = head;

 if (size == 1) {
 head = null;
 tail = null;
 size--;
 return currNode.getTweet();
 }
 // Handle case where node to be deleted is the head
 if (index == 0) {
 head = head.getNext();
 size--;
 return currNode.getTweet();
 }
 // Find the node immediately before the node to be deleted
 for (int i = 0; i < index - 1; i++) {
 currNode = currNode.getNext();
 }

 size--;

 TweetNode del = currNode.getNext();
 currNode.setNext(del.getNext());
 del.setNext(null);

 if (currNode.getNext() == null) {
 tail = currNode;
 }

 return del.getTweet();
 }


 /**
 * Sets the iteration mode of this TwitterFeed
 *
 * @param m - the iteration mode; any value from the TimelineMode enum
 */
 public void setMode(TimelineMode m) {
 this.mode = m;
 }

 /**
 * Creates and returns the correct type of iterator based on the current mode of this TwitterFeed
 *
 * @return any of ChronoTwiterator, VerifiedTwiterator, or RatioTwiterator, initialized to the head
 * of this TwitterFeed list
 */

 @Override

 public Iterator<Tweet> iterator() {
 //If the mode is set to TimelineMode.CHRONOLOGICAL, then a ChronoTwiterator
 // instance is returned, initialized with the head node of the timeline.
 if (mode == TimelineMode.CHRONOLOGICAL) {
 return new ChronoTwiterator(head);
 } else if (mode == TimelineMode.VERIFIED_ONLY) {
 return new VerifiedTwiterator(head);
 }
 //If the mode is set to TimelineMode.LIKE_RATIO, then a RatioTwiterator
 // instance is returned, initialized
 // with the head node of the timeline and the given ratio threshold.
 else if (mode == TimelineMode.LIKE_RATIO) {
 return new RatioTwiterator(head, ratio);
 } else {
 return null;
 }
 }
}


