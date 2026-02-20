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
import java.util.Calendar;
import java.util.Iterator;

/**
 * Contains the Tester for the Project
 */
public class TwiteratorTester {

 public static void main(String args[]) {
 Tweet.setCalendar(Calendar.getInstance());

 System.out.println("testUser(): " + testUser());
 System.out.println("testTweet(): " + testTweet());
 System.out.println("testNode(): " + testNode());
 System.out.println("testAddTweet(): " + testAddTweet());
 System.out.println("testInsertTweet(): " + testInsertTweet());
 System.out.println("testDeleteTweet(): " + testDeleteTweet());
 System.out.println("testChronoTwiterator(): " + testChronoTwiterator());
 System.out.println("testVerifiedTwiterator(): " + testVerifiedTwiterator());
 System.out.println("testRatioTwiterator(): " + testRatioTwiterator());
 }

 // Use the current system time as the default time for Tweets
 public static boolean testUser() {
 Tweet.setCalendar(Calendar.getInstance());

 // testing the creating of the user here
 User user1 = new User("MR.");
 // Verify that the user is not initially verified
 if (user1.isVerified()) {
 // If the user is verified, the test fails
 return false;
 }

 // Test creating a User object with a null username

 try {
 User user2 = new User(null);
 return false;
 // If we get here, the test fails because an IllegalArgumentException
 // should have been thrown
 } catch (IllegalArgumentException e) {
 // We expect an IllegalArgumentException to be thrown, so we catch it and move on
 }
 try {
 User user3 = new User("M*R.");
 return false;
 } catch (IllegalArgumentException e) {
 // We expect an IllegalArgumentException to be thrown, so we catch it and move on

 }

 // Verify that we can verify a user and that their verified status is updated
 user1.verify();
 if (!user1.isVerified()) {
 // If the user is not verified after calling verify(), the test fails
 return false;
 }

 return true;
 }

 public static boolean testTweet() {
 Tweet.setCalendar(Calendar.getInstance());
 Calendar test = Calendar.getInstance();
 test.set(2012, Calendar.MAY, 22, 14, 46, 03);
 Tweet.setCalendar(test);

 // Test the creation of the tweet
 User user = new User("MR.");
 Tweet tweet1 = new Tweet(user, "Morning tweet");
 if (!tweet1.getText().equals("Morning tweet")) {
 return false;
 }
 if (tweet1.getTotalEngagement() != 0) {
 return false;
 }
 if (tweet1.isUserVerified()) {
 return false;
 }
 if (tweet1.getLikesRatio() != -1.0) {
 return false;
 }

 // adds invalid arguements just to check
 try {
 Tweet tweet2 = new Tweet(null, "Morning tweet");
 return false;

 } catch (NullPointerException e) {
 // user cannot be null
 }
 try {
 Tweet tweet3 = new Tweet(user, null);
 return false;

 } catch (NullPointerException e) {
 //the user cannot be null
 }
 // Test the functionality of the like() and retweet() methods.
 tweet1.like();
 tweet1.retweet();
 String expected = "tweet from @MR. at Sat Apr 22 14:46:03 CDT 2023:\n-- Morning tweet\n"
 + "-- likes: 1\n" + "-- retweets: 1";
 if (!tweet1.toString().equals(expected)) {
 return false;
 }
 return true;
 }

 public static boolean testNode() {
 try {
 Tweet.setCalendar(Calendar.getInstance());

 // setup for method
 User user1 = new User("MR.");
 Tweet tweet1 = new Tweet(user1, "Hey, how are you!");
 User user2 = new User("Srijan");
 Tweet tweet2 = new Tweet(user2, "How's your day going!");
 User user3 = new User("Gupta");
 Tweet tweet3 = new Tweet(user3, "what is wrong?");
 TweetNode node1 = new TweetNode(tweet1);
 TweetNode node2 = new TweetNode(tweet2);
 TweetNode node3 = new TweetNode(tweet3, node2);
 TweetNode node4 = new TweetNode(tweet1, null);

 // Test for the presence of links in the tweet.
 if (!node3.getNext().equals(node2) || node4.getNext() != null) {
 System.out.println("Error");
 return false;
 }
 node1.setNext(node2);

 // Verify that the node, tweet, and link objects are functioning properly.
 if (node1.getTweet().equals(tweet1) && node2.getTweet().equals(tweet2) && node1.getNext().equals(node2)
 && node2.getNext() != null) {
 return false;
 }
 return true;
 }

 // Test to ensure that a NullPointerException is thrown when creating
 // a Tweet with a null argument.
 catch (NullPointerException e) {
 System.out.println("Error: " + e.getMessage());
 return false;
 }
 }

 public static boolean testAddTweet() {
 Tweet.setCalendar(Calendar.getInstance());

 // test for an empty Twitter feed
 TwitterFeed feed = new TwitterFeed();
 if (!feed.isEmpty() || feed.size() != 0) {
 return false;
 }

 // Test for a Twitter feed with only one tweet.
 Tweet tweet1 = new Tweet(new User("MR."), "Tweet 1");
 feed.addFirst(tweet1);
 if (feed.isEmpty() || feed.size() != 1 || feed.get(0) != tweet1 || !feed.contains(tweet1)
 || feed.getHead() != tweet1 || feed.getTail() != tweet1) {
 return false;
 }

 // This test checks the behavior of a TwitterFeed instance with two tweets.
 Tweet tweet2 = new Tweet(new User("MR."), "Tweet 2");
 feed.addLast(tweet2);
 if (feed.isEmpty())
 return false;
 if (feed.size() != 2)
 return false;
 if (!feed.contains(tweet2))
 return false;
 if (feed.get(1) != tweet2)
 return false;
 if (feed.getHead() != tweet1)
 return false;
 if (feed.getTail() != tweet2)
 return false;

 return true;
 }

 public static boolean testInsertTweet() {
 Tweet.setCalendar(Calendar.getInstance());

 TwitterFeed feed = new TwitterFeed();
 Tweet tweet1 = new Tweet(new User("MR."), "Tweet 1");
 Tweet tweet2 = new Tweet(new User("Srijan"), "Tweet 2");
 Tweet tweet3 = new Tweet(new User("Gupta"), "Tweet 3");
 Tweet[] twitterFeed = {tweet1, tweet2, tweet3};
 for (int i = 0; i < twitterFeed.length; i++) {
 feed.add(i, twitterFeed[i]);
 }

 // Test the correctness of inserting a tweet into the Twitter feed.
 if (feed.get(0).equals(tweet1) && feed.get(1).equals(tweet2) && feed.get(2).equals(tweet3)
 && feed.getHead().equals(tweet1) && feed.getTail().equals(tweet3) && twitterFeed.length == feed.size()) {
 return true;
 }
 return false;
 }

 public static boolean testDeleteTweet() {
 Tweet.setCalendar(Calendar.getInstance());

 TwitterFeed feed = new TwitterFeed();
 Tweet tweet1 = new Tweet(new User("MR."), "Tweet 1");
 Tweet tweet2 = new Tweet(new User("Srijan"), "Tweet 2");
 Tweet tweet3 = new Tweet(new User("Gupta"), "Tweet 3");
 Tweet tweet4 = new Tweet(new User("Sgupta"), "Tweet 4");
 Tweet tweet5 = new Tweet(new User("Iamgod"), "Tweet 5");
 Tweet[] tweets = {tweet1, tweet2, tweet3, tweet4, tweet5};
 for (Tweet tweet : tweets) {
 feed.addLast(tweet);
 }

 // Test to verify the correct removal of the last tweet from the feed
 Tweet deletedTweet = feed.delete(feed.size() - 1);
 if (!deletedTweet.equals(tweet5) || !feed.getTail().equals(tweet4)) {
 return false;
 }

 // Test removing the first tweet in the feed.
 deletedTweet = feed.delete(0);
 if (!deletedTweet.equals(tweet1) || !feed.getHead().equals(tweet2)) {
 return false;
 }

 // Test for removing a tweet from the middle of the Twitter feed.
 deletedTweet = feed.delete(1);
 if (!deletedTweet.equals(tweet3)) {
 return false;
 }
 if (!feed.get(1).equals(tweet4))
 return false;
 return true;
 }

 public static boolean testChronoTwiterator() {
 Tweet.setCalendar(Calendar.getInstance());

 TwitterFeed feed = new TwitterFeed();
 User user1 = new User("MR.");
 User user2 = new User("Srijan");
 User user3 = new User("Gupta");
 feed.addLast(new Tweet(user1, "Tweet 1"));
 feed.addLast(new Tweet(user2, "Tweet 2"));
 feed.addLast(new Tweet(user3, "Tweet 3"));

 // Test the functionality of the iterator.
 Iterator<Tweet> iterator = feed.iterator();
 int i = 1;
 while (iterator.hasNext()) {
 Tweet tweet = iterator.next();
 if (!tweet.getText().equals("Tweet " + i)) {
 return false;
 }
 i++;
 }
 //Passes if we sucessfuly iterated over all 3 values
 // no false value has been returned.
 return i == 4;
 }


 public static boolean testVerifiedTwiterator() {
 Tweet.setCalendar(Calendar.getInstance());

 TwitterFeed feed = new TwitterFeed();
 User user1 = new User("MR.");
 User user2 = new User("Srijan");
 User user3 = new User("Gupta");
 user3.verify();
 feed.addLast(new Tweet(user1, "Tweet 1"));
 feed.addLast(new Tweet(user2, "Tweet 2"));
 feed.addLast(new Tweet(user3, "Tweet 3"));

 // Test the iterator method by iterating over all the tweets
 // in the feed, and verifying that the text of each tweet
 // matches the expected format. If all tweets are correctly iterated over,
 // return true, otherwise return false.
 Iterator<Tweet> iterator = feed.iterator();
 int i = 1;
 while (iterator.hasNext()) {
 Tweet tweet = iterator.next();
 if (!tweet.getText().equals("Tweet " + i)) {
 return false;
 }
 i++;
 }
 return true;
 }

 public static boolean testRatioTwiterator() {
 Tweet.setCalendar(Calendar.getInstance());

 // Sets up components for Testing
 TwitterFeed feed = new TwitterFeed();
 User user1 = new User("MR.");
 User user2 = new User("Srijan");
 User user3 = new User("Gupta");
 Tweet tweet1 = new Tweet(user1, "Tweet 1");
 Tweet tweet2 = new Tweet(user2, "Tweet 2");
 Tweet tweet3 = new Tweet(user3, "Tweet 3");
 tweet1.like();
 for (int i = 0; i < 2; i++)
 tweet2.like();
 for (int i = 0; i < 3; i++)
 tweet3.like();
 for (int i = 0; i < 3; i++)
 tweet3.retweet();
 feed.addLast(tweet1);
 feed.addLast(tweet2);
 feed.addLast(tweet3);

 // This check if the iterator is
 // correct and works as expected.
 double threshold = 0.5;
 feed.setMode(TimelineMode.LIKE_RATIO);
 Iterator<Tweet> iterator = feed.iterator();
 while (iterator.hasNext()) {
 Tweet tweet = iterator.next();
 double likesRatio = tweet.getLikesRatio();
 if (likesRatio < threshold) {
 return false;
 }
 }
 return true;
 }
}
