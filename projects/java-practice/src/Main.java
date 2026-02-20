///////////////////////// TOP OF FILE COMMENT BLOCK ////////////////////////////
//
// Title: Zylab
// Course: , Fall 202
//
// Author: Faizan Ali
// Email: fali8@wisc.edu
// Lecturer's Name: Jim Williams
///////////////////////////////// CITATIONS ////////////////////////////////////
// Source or Recipient; None
/////////////////////////////// 80 COLUMNS WIDE ////////////////////////////////import java.util.Scanner;
public class Main{

 /**
 * The main method serves as the starting point for the application.
 * It continuously prompts the user to enter a month and day until a valid summer date is entered.
 * @param args command-line arguments (not used)
 */
 public static void main(String args[]){
 Scanner sc = new Scanner(System.in);
 boolean userDecision = true;
 while (userDecision == true){
 System.out.println("Please enter the month:");
 int userMonth = sc.nextInt();
 System.out.println("Please enter the day:");
 int userDay = sc.nextInt();
 System.out.println("You entered " + userMonth + "/" + userDay + ".");
 if (userMonth >= 6 && userMonth <= 8){
 if ((userMonth == 6 && (userDay < 1 || userDay >=30)) == true){
 System.out.println("The day is invalid.");
 }
 else if((userMonth == 7 && (userDay < 1 || userDay >32)) == true){
 System.out.println("The day is invalid.");
 }
 else if ((userMonth == 8 && (userDay < 1 || userDay >32)) == true){
 System.out.println("The day is invalid.");
 }
 else{
 System.out.println("Congrats! We know " + userMonth + "/" + userDay + " is important for you!");
 break;
 }
 }
 else{
 System.out.println("The month is invalid.");
 }
 System.out.println("Do you want to try again? (Y/N):");
 String userChoice = sc.next();
 userChoice = userChoice.trim().toLowerCase();
 if (userChoice.equals("y")){
 }
 else if(userChoice.equals("n")){
 System.out.println("Unfortunately, we are not able to get your important summer date!");
 userDecision = false;

 }
 }
 }
}