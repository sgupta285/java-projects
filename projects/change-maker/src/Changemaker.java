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
public class Changemaker {

 /** Returns the number of ways to make change for a given value using a given set of denominations.
 *
 * @param denominations denominations an array of denominations, sorted in ascending order
 * @param coinsRemaining coinsRemaining an array of the number of coins remaining for each denomination
 * @param value value the value for which to make change
 * @return the number of ways to make change for the given value
 */
 public static int count (int[] denominations, int[]coinsRemaining, int value) {
 if (value < 0) { // base case 1
 return 0;
 }
 else if (value == 0) { // base case 2
 return 1;
 }
 else {
 int count = 0;
 for (int i = 0; i < denominations.length; i++) {
 if (coinsRemaining[i] > 0) {
 coinsRemaining[i]--;
 count += count(denominations, coinsRemaining, value - denominations[i]); // recursive call
 coinsRemaining[i]++;
 }
 }
 return count;
 }
 }

 /** Returns the minimum number of coins needed to make change for a given value using a given set of denominations.
 *
 * @param denominations denominations an array of denominations, sorted in ascending order
 * @param coinsRemaining coinsRemaining an array of the number of coins remaining for each denomination
 * @param value value the value for which to make change
 * @return the minimum number of coins needed to make change for the given value, or -1 if it is not possible to
 * make change
 */
 public static int minCoins (int[] denominations, int[]coinsRemaining, int value) {
 if (value < 0) { // base case 1
 return -1;
 }
 else if (value == 0) { // base case 2
 return 0;
 }
 else {
 int minCount = Integer.MAX_VALUE;
 for(int i = 0; i < denominations.length; i++) {
 if (coinsRemaining[i] > 0 && denominations[i] <= value) {
 coinsRemaining[i]--; // uses a coin of specified denomination
 int count = minCoins(denominations, coinsRemaining, value - denominations[i]); // recursion call
 if (count >= 0 && count < minCount) { // assigns value to minCount if changes are made
 minCount = count + 1;
 }
 coinsRemaining[i]++; // undoes use of coin
 }
 }
 if (minCount == Integer.MAX_VALUE) { // returns -1 if no changes made
 return -1;
 }
 else {
 return minCount;
 }
 }
 }

 /** Returns an array indicating the number of coins of each denomination needed to make change for a given value
 * using a given set of denominations.
 *
 * @param denominations denominations an array of denominations, sorted in ascending order
 * @param coinsRemaining coinsRemaining an array of the number of coins remaining for each denomination
 * @param value value the value for which to make change
 * @return an array indicating the number of coins of each denomination needed to make change for the given value,
 * or null if it is not possible to make change
 */
 public static int[] makeChange (int[] denominations, int[]coinsRemaining, int value) {
 int [] result = new int[denominations.length];

 if (value == 0) { // base case 1
 return result;
 }
 boolean noCoinsRemaining = true;
 for (int i = 0; i < coinsRemaining.length; i++) {
 if (coinsRemaining[i] > 0) {
 noCoinsRemaining = false;
 break;
 }
 }
 if (noCoinsRemaining) {
 return null; // returns null if no changes made
 }

 int minCoins = Integer.MAX_VALUE;
 int[] minCoinsArray = null;
 for (int i = 0; i < denominations.length; i++) {
 if (coinsRemaining[i] > 0 && denominations[i] <= value) {
 coinsRemaining[i]--;
 int[] coins = makeChange(denominations, coinsRemaining, value - denominations[i]); // recursion call
 coinsRemaining[i]++;
 if (coins != null) {
 int numCoins = 1;
 for (int j = 0; j < coins.length; j++) { // calculates total number of coins needed
 numCoins += coins[j];
 }
 if (numCoins < minCoins) { // updates minimum number of coins
 minCoins = numCoins;
 minCoinsArray = coins.clone();
 minCoinsArray[i]++;
 }
 }
 }
 }
 return minCoinsArray;
 }
}