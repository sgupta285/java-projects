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
import java.util.Calendar;
import java.util.Date;

public class Tweet extends Object {

 private static Calendar dateGenerator;
 private static final int MAX_LENGTH = 280;
 private int numLikes;
 private int numRetweets;
 private String text;
 private Date timestamp;
 private User user;

 public Tweet(User user, String text)
 throws IllegalArgumentException, NullPointerException, IllegalStateException {
 if (text.length() > this.MAX_LENGTH) {
 throw new IllegalArgumentException();
 }
 if (text == null || user == null) {
 throw new NullPointerException();
 }
 if (dateGenerator == null) {
 throw new IllegalStateException();
 }
 this.numLikes = 0;
 this.user = user;
 this.text = text;
 this.numRetweets = 0;
 this.timestamp = dateGenerator.getTime();
 }

 public static void setCalendar(Calendar c) {
 if (c == null) {
 dateGenerator = Calendar.getInstance();
 return;
 }
 dateGenerator = c;
 }

 public String getText() {
 return this.text;
 }

 public int getTotalEngagement() {
 return this.numLikes + this.numRetweets;
 }

 public boolean isUserVerified() {
 return user.isVerified();
 }

 public double getLikesRatio() {
 int te = getTotalEngagement();
 if (te == 0) {
 return -1;
 }
 return numLikes / te;
 }

 public void like() {
 this.numLikes++;
 }

 public void retweet() {
 this.numRetweets++;
 }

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

 @Override
 public String toString() {
 String a = "";
 if (user.isVerified()) {
 a = "*";
 }
 String s = "tweet from " + user.getUsername() + a + "at" + timestamp + ":" + "\n-- " + this.text
 + "\n-- likes: " + this.numLikes + "\n-- retweets: " + this.numRetweets;
 return s;

 }


}
