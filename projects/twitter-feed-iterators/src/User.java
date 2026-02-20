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
public class User extends Object {


 private boolean isVerified;
 // The verified status of this User (whether they have a blue checkmark or not)
 private String username; // The username this User tweets under


 public User(String username)throws IllegalArgumentException {
 if (username == null || username.contains("") || username.isEmpty()) {
 throw new IllegalArgumentException();
 }
 this.isVerified = false;
 this.username = username;
 // TODO Auto-generated constructor stub
 }

 public String getUsername() {
 return this.username;
 }

 public boolean isVerified() {
 if (isVerified) {
 return true;
 }
 return false;
 }

 public void verify() {
 this.isVerified = true;
 }

 public void revokeVerification() {
 isVerified = false;
 }

 @Override
 public String toString() {
 if (isVerified) {
 return "@" + this.username + "*";
 } else {
 return "@" + this.username;
 }
 }

}
