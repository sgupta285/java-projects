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
import java.util.Date;

/**
 * This class models a tweet
 */
public class Tweet extends Object {

 // A shared Calendar object for this class to use to generate consistent dates
 private static Calendar dateGenerator;

 // The User associated with this tweet
 private User user;

 // The text of this tweet
 private String text;

 // The number of likes this tweet has
 private int numLikes;

 // The number of retweets this tweet has
 private int numRetweets;

 // The date and time this tweet was posted
 private Date timestamp;

 // A value determining the maximum length of a tweet
 private static final int MAX_LENGTH = 280;

 /**
 * Creates a fresh, new tweet by the given user
 *
 * @param user - the User posting this tweet
 * @param text - the text of the tweet
 * @throws IllegalArgumentException
 * @throws NullPointerException
 * @throws IllegalStateException
 */
 public Tweet(User user, String text) throws IllegalArgumentException, NullPointerException, IllegalStateException {
 if (text == null || user == null) {
 throw new NullPointerException();
 }
 if (text.length() > MAX_LENGTH) {
 throw new IllegalArgumentException();
 }
 if (dateGenerator == null) {
 throw new IllegalStateException();
 }

 this.user = user;
 this.text = text;
 this.numLikes = 0;
 this.numRetweets = 0;
 this.timestamp = dateGenerator.getTime();
 }


 /**
 * Initializes the dateGenerator static field to the provided Calendar object
 *
 * @param calendar - the Calendar to use for date generation for this run of the program
 */
 public static void setCalendar(Calendar calendar) {
 if (calendar == null) {
 dateGenerator = Calendar.getInstance();
 } else {
 dateGenerator = calendar;
 }
 }


 /**
 * Accesses the text of this tweet
 *
 * @return the text of this tweet
 */
 public String getText() {
 return this.text;
 }

 /**
 * Gets the total engagement numbers (likes + retweets) of this tweet
 *
 * @return the total engagement of this tweet
 */
 public int getTotalEngagement() {
 return this.numLikes + this.numRetweets;
 }

 /**
 * Checks whether the author of this tweet is a verified user
 *
 * @return true if this tweet's User is verified, false otherwise
 */
 public boolean isUserVerified() {
 return user.isVerified();
 }

 /**
 * Returns the proportion of the total engagement that is composed of "likes"
 *
 * @return the ratio of likes to total engagement
 */
 public double getLikesRatio() {
 int numEngagement = getTotalEngagement();
 if (numEngagement == 0) {
 return -1.0; // Return a double value instead of an integer.
 }
 return (double) numLikes / numEngagement; // Cast numLikes to a double before division to ensure a double result.
 }


 /**
 * Add one (1) to the number of likes for this tweet
 */
 public void like() {
 this.numLikes++;
 }

 /**
 * Add one (1) to the number of retweets for this tweet
 */
 public void retweet() {
 this.numRetweets++;
 }

 /**
 * Compares the contents of this tweet to the provided object
 *
 * @param o - the object to compare this Tweet to
 * @return true if this Tweet is equivalent to the provided object, false otherwise
 */
 @Override
 public boolean equals(Object o) {
 if (o instanceof Tweet) {
 Tweet t = (Tweet) o;
 if (t.user.toString().equals(this.user.toString())) {
 if (t.text.equals(this.text)) {
 if (t.timestamp.compareTo(this.timestamp) == 0) {
 return true;
 }
 return false;
 }
 return false;
 }
 return false;
 }
 return false;
 }

 /**
 * A string representation of this tweet
 *
 * @return a formatted string representation of this tweet
 */
 @Override
 public String toString() {
 String s = "tweet from" + user.toString() + " at " + timestamp.toString() + ":\n"
 + "-- " + this.text + "\n"
 + "-- likes: " + this.numLikes + "\n"
 + "-- retweets: " + this.numRetweets;
 return s;
 }
}


