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

/**
 *
 */
public class TwitterFeed implements ListADT<Tweet>, Iterable<Tweet> {

 private TweetNode head;

 private TweetNode tail;

 private int size;

 private TimelineMode mode;

 private static double ratio = 0.5;

 public TwitterFeed() {
 head = null;
 tail = null;
 size = 0;
 mode = TimelineMode.CHRONOLOGICAL;
 }

 public int size() {
 return size;
 }

 public boolean isEmpty() {
 if (size == 0) {
 return true;
 }
 else {
 return false;
 }
 }

 public boolean contains(Tweet findObject) {
 TweetNode currNode = head;

 while (currNode != null) {
 if (currNode.getTweet().equals(findObject)) {
 return true;
 }
 currNode = currNode.getNext();
 }
 return false;
 }

 public int indexOf(Tweet findObject) {
 TweetNode currNode = head;
 int currIndex = 0;

 while (currNode != null) {
 if (currNode.getTweet().equals(findObject)) {
 return currIndex;
 }
 currNode = currNode.getNext();
 currIndex++;
 }
 return -1;
 }

 public Tweet get(int index) throws IndexOutOfBoundsException {
 if (index < 0 || index > size) {
 throw new IndexOutOfBoundsException("Index is out of bounds of the Linked List.");
 }
 TweetNode currNode = head;
 for (int i = 0; i < index; i++) {
 currNode = currNode.getNext();
 }
 return currNode.getTweet();
 }

 public Tweet getHead() throws NoSuchElementException {
 if (isEmpty()) {
 throw new NoSuchElementException("Twitter Feed is empty. Please add something to the feed.");
 }
 return head.getTweet();
 }

 public Tweet getTail() throws NoSuchElementException {
 if (isEmpty()) {
 throw new NoSuchElementException("Twitter Feed is empty. Please add something to the feed.");
 }
 return tail.getTweet();
 }

 public void addLast(Tweet newObject) {
 TweetNode newNode = new TweetNode(newObject);

 if (isEmpty()) {
 addToEmpty(newObject);
 } else {
 tail.setNext(newNode);
 tail = newNode;
 }

 size++;

 }

 public void addFirst(Tweet newObject) {
 TweetNode newNode = new TweetNode(newObject);
 if (isEmpty()) {
 addToEmpty(newObject);
 } else {
 newNode.setNext(head);
 head = newNode;
 }

 size++;
 }

 public void add(int index, Tweet newObject) {

 if (index < 0 || index > size) {
 throw new IndexOutOfBoundsException("Invalid Index");
 }

 if (index == 0) {
 addFirst(newObject);
 } else if (index == size) {
 addLast(newObject);
 } else {
 TweetNode newNode = new TweetNode(newObject);
 TweetNode currNode = head;
 for (int i = 0; i < index - 1; i++) {
 currNode = currNode.getNext();
 }
 newNode.setNext(currNode.getNext());
 currNode.setNext(newNode);
 size++;
 }

 }

 private void addToEmpty(Tweet newObject) {
 TweetNode node1 = new TweetNode(newObject);
 // sets the tail and the head of the linked list to this new node
 this.head = node1;
 this.tail = node1;
 size++; // increments the size by 1
 }

 public Tweet delete(int index) throws IndexOutOfBoundsException {

 if (index < 0 || index >= size) {
 throw new IndexOutOfBoundsException("Invalid Index");
 }

 TweetNode currNode = head;

 if (size == 1) {
 Tweet temp1 = head.getTweet();
 head = null;
 tail = null;
 size--;
 return temp1;
 }

 if (index == 0) {
 Tweet temp2 = head.getTweet();
 head = head.getNext();

 size--;
 return temp2;

 } else {
 for (int i = 0; i < index - 1; i++) {
 currNode = currNode.getNext();
 }
 size--;
 TweetNode del = currNode.getNext();
 currNode.setNext(del.getNext());
 del.setNext(null);
 Tweet temp3 = del.getTweet();
 if (currNode.getNext() == null) {
 tail = currNode;
 }
 return temp3;
 }

 }

 public void setMode(TimelineMode m) {
 this.mode = m;
 }

 public Iterator<Tweet> iterator() {
 if (mode == TimelineMode.CHRONOLOGICAL) {
 return new ChronoTwiterator(head);
 }
 else if (mode == TimelineMode.VERIFIED_ONLY) {
 return new VerifiedTwiterator(head);
 }
 else if (mode == TimelineMode.LIKE_RATIO) {
 return new RatioTwiterator(head, ratio);
 }
 else {
 return null;
 }
 }

}

