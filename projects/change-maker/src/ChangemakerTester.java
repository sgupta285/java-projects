//////////////// FILE HEADER (INCLUDE IN EVERY FILE) //////////////////////////
//
// Title: PO6 ChangeMaker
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
import java.util.Arrays;
public class ChangemakerTester {
 public static void main(String[] args) {

 System.out.println("testCountBase: " + (testCountBase() ? "passed" : "failed"));
 System.out.println("testCountRecursive: " + (testCountRecursive() ? "passed" : "failed"));
 System.out.println("testMinCoinsBase: " + (testMinCoinsBase() ? "passed" : "failed"));
 System.out.println("testMinCoinsRecursive: " + (testMinCoinsRecursive() ? "passed" : "failed"));
 System.out.println("testMakeChangeBase: " + (testMakeChangeBase() ? "passed" : "failed"));
 System.out.println("testMakeChangeRecursive: " + (testMakeChangeRecursive() ? "passed" : "failed"));
 }

 public static boolean testCountBase() {

 //count() return 0 when value is negative

 {
 int[] denominations = {1, 5, 10, 25};
 int[] coinsRemaining = {1, 5, 1, 5};

 int actual = Changemaker.count(denominations, coinsRemaining, -3);
 int expected = 0;

 if (expected != actual) {
 return false;
 }
 }

 //count() returns 0 when value is positive but there is no way to make change
 {
 int[] denominations = {1, 5, 10, 25};
 int[] coinsRemaining = {1, 0, 0, 0};

 int actual = Changemaker.count(denominations, coinsRemaining, -3);
 int expected = 0;

 if (expected != actual) {
 return false;
 }
 }

 //count() returns 1 when value = 0
 {
 int[] denominations = {1, 5, 10, 25};
 int[] coinsRemaining = {1, 5, 1, 5};

 int actual = Changemaker.count(denominations, coinsRemaining, 0);
 int expected = 1;

 if (expected != actual) {
 return false;
 }

 }

 //All test cases passed
 return true;

 }

 public static boolean testCountRecursive() {

 // count() counts the number of ways to make change given atleast 3 different coins

 {
 int[] denominations = {1, 5, 10, 25};
 int[] coinsRemaining = {1, 1, 1, 1};


 int actual = Changemaker.count(denominations, coinsRemaining, 36);
 int expected = 6;

 if (actual != expected) {
 return false;
 }

 }

 // count() counts the number of ways to make change when there are atleast 2 optimal solutions

 {
 int[] denominations = {2, 5, 7, 10};
 int[] coinsRemaining = {1, 1, 1, 1};

 int actual = Changemaker.count(denominations, coinsRemaining, 12);
 int expected = 4;

 if (actual != expected) {
 return false;
 }

 }

 //Count number of ways to make change when greedy algorithm doesn't produce a result with the minimum number of coins


 {

 int[] denominations = {1, 5, 6, 9};
 int[] coinsRemaining = {2, 1, 1, 1};

 int actual = Changemaker.count(denominations, coinsRemaining, 11);
 int expected = 5;

 if (actual != expected) {
 return false;
 }

 }

 //All test cases passed
 return true;
 }


 public static boolean testMinCoinsBase() {

 // minCoins() returns -1 when value is negative

 {
 int[] denominations = {1, 5, 10, 25};
 int[] coinsRemaining = {1, 1, 1, 1};

 int actual = Changemaker.minCoins(denominations, coinsRemaining, -1);
 int expected = -1;

 if (actual != expected) {
 return false;
 }

 }

 //minCoins() returns -1 when value is positive but there is no way to make change

 {
 int[] denominations = {1, 5, 10, 25};
 int[] coinsRemaining = {0, 0, 0, 0};

 int actual = Changemaker.minCoins(denominations, coinsRemaining, 8);
 int expected = -1;

 if (actual != expected) {
 return false;
 }


 }

 //minCoins() return 0 when value = 0

 {
 int[] denominations = {1, 5, 10, 25};
 int[] coinsRemaining = {1, 1, 1, 1};

 int actual = Changemaker.minCoins(denominations, coinsRemaining, 0);
 int expected = 0;

 if (actual != expected) {
 return false;
 }

 }

 //All test cases passed
 return true;
 }

 public static boolean testMinCoinsRecursive() {


 //minCoins() returns the correct result in a scenario in which at least three different coins must be used.
 //The expected answer is 3.
 {
 int[] denominations = {1, 5, 10, 25};
 int[] coinsRemaining = {1, 1, 1, 1};


 int actual = Changemaker.minCoins(denominations, coinsRemaining, 16);
 int expected = 3;

 if (actual != expected) {
 return false;
 }

 }

 //minCoins() returns the correct result in a scenario in which there are at least two different
 //ways to make change using the same optimal number of coins.The expected answer is 2.

 {

 int[] denominations = {1, 5, 10, 25};
 int[] coinsRemaining = {1, 1, 1, 1};

 int actual = Changemaker.minCoins(denominations, coinsRemaining, 6);
 int expected = 2;

 if (actual != expected) {
 return false;
 }

 }

 // minCoins() returns the correct result in a scenario in which always choosing the largest coin
 //first does not produce a result with the minimum number of coins used.The expected answer is 2.

 {
 int[] denominations = {1, 5, 20, 25};
 int[] coinsRemaining = {2, 3, 2, 2};

 int actual = Changemaker.minCoins(denominations, coinsRemaining, 40);
 int expected = 2;

 if (actual != expected) {
 return false;
 }

 }

 //All test cases passed
 return true;
 }


 public static boolean testMakeChangeBase() {

 {

 //makeChange() returns null when value is negative

 int[] denominations = {1, 5, 10, 25};
 int[] coinsRemaining = {1, 1, 1, 1};


 int[] actual = Changemaker.makeChange(denominations, coinsRemaining, -1);

 if (actual != null) {
 return false;

 }
 }

 //makeChange() returns null when value is positive but there is no way to make change
 {
 int[] denominations = {1, 5, 10, 25};
 int[] coinsRemaining = {1, 0, 0, 0};

 int[] actual = Changemaker.makeChange(denominations, coinsRemaining, 10);

 if (actual != null) {
 return false;

 }


 }

 // makeChange() returns an array of all 0 when value = 0
 {

 int[] denominations = {1, 5, 10, 25};
 int[] coinsRemaining = {1, 0, 1, 0};

 int[] actual = Changemaker.makeChange(denominations, coinsRemaining, 0);
 int[] expected = {0, 0, 0, 0};


 if (!Arrays.equals(actual, expected)) {
 return false;

 }

 }

 return true;
 }

 public static boolean testMakeChangeRecursive() {

 //makeChange() returns an optimal array in a scenario in which at least three different coins
 //must be used to make change

 {
 int[] denominations = {1, 5, 10, 25};
 int[] coinsRemaining = {1, 1, 1, 1};

 int[] actual = Changemaker.makeChange(denominations, coinsRemaining, 40);
 int[] expected = {1, 0, 1, 1};

 if (!Arrays.equals(actual, expected)) {
 return false;
 }
 }

 //makeChange() returns an optimal array in a scenario in which there are at least two different
 //ways to make change using the same optimal number of coins

 {
 int[] denominations = {2, 5, 7, 10};
 int[] coinsRemaining = {1, 1, 1, 1};

 int[] actual = Changemaker.makeChange(denominations, coinsRemaining, 12);
 int[] expected = {0, 1, 1, 0};

 if (!Arrays.equals(actual, expected)) {
 return false;
 }
 }

 //makeChange() returns an optimal array in a scenario in which always choosing the largest coin
 //first does not produce a result with the minimum number of coins used.

 {
 int[] denominations = {1, 5, 6, 9};
 int[] coinsRemaining = {2, 1, 1, 1};

 int[] actual = Changemaker.makeChange(denominations, coinsRemaining, 11);
 int[] expected = {0, 1, 1, 0};

 if (!Arrays.equals(actual, expected)) {
 return false;
 }
 }

 return true;
 }
}



