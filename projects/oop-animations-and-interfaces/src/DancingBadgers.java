//////////// FILE HEADER (INCLUDE IN EVERY FILE) //////////////////////////
//
// Title: Dancing Badgers 3
// Course: Spring 2023
//
// Author: Srijan Gupta
// Email: sgupta285@wisc.edu
// Lecturer: Hobbes LeGault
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
// Persons: None
// Online Sources: None
//
///////////////////////////////////////////////////////////////////////////////import java.io.File;
import java.util.ArrayList;
import java.util.Random;
import processing.core.PApplet;
import processing.core.PImage;
import java.io.File;

/**
 * This is the main class for the p03 Dancing Bangers II program
 *
 */
public class DancingBadgers extends PApplet {

 /**
 * backgound image
 */
 private static PImage backgroundImage; // backgound image

 /**
 * arraylist storing Thing objects
 */
 private static ArrayList<Thing> things; // arraylist storing Thing objects

 /**
 * Generator of random numbers
 */
 private static Random randGen; // Generator of random numbers

 /**
 * Maximum number of Badger objects allowed in the basketball court
 */
 private static int badgersCountMax;

 /**
 * Driver method to run this graphic application
 *
 * @param args list of input arguments if any
 */
 public static void main(String[] args) {
 PApplet.main("DancingBadgers");
 }

 public DancingBadgers() {}

 private boolean danceShowOn;

 private static DanceStep[] badgersDanceSteps = new DanceStep[] {DanceStep.LEFT,
 DanceStep.RIGHT, DanceStep.RIGHT, DanceStep.LEFT, DanceStep.DOWN,
 DanceStep.LEFT, DanceStep.RIGHT, DanceStep.RIGHT, DanceStep.LEFT, DanceStep.UP};

 // array storing the positions of the dancing badgers at the start of the dance show

 private static float[][] startDancePositions = new float[][] {{300, 250}, {364, 250}, {428, 250}, {492, 250}, {556, 250}};
 /**
 * Sets the size of the display window of this graphic application
 */

 @Override
 public void settings() {
 this.size(800, 600);
 }
 /**
 * Defines initial environment properties of this graphic application.
 * This method initializes all the data fields defined in this class.
 */
 @Override
 public void setup() {
 this.getSurface().setTitle("P5 Dancing Badgers"); // displays the title of the screen
 this.textAlign(3, 3); // sets the alignment of the text
 this.imageMode(3); // interprets the x and y position of an image to its center
 this.focused = true; // confirms that this screen is "focused", meaning
 DancingBadgers.backgroundImage = this.loadImage("images" + File.separator + "background.png");
 DancingBadgers.badgersCountMax = 5;
 Thing.setProcessing(this);
 DancingBadgers.things = new ArrayList<Thing>();
 things.add(new Thing(50,50, "target.png"));
 things.add(new Thing(750,550, "target.png"));
 things.add(new Thing(750,50, "shoppingCounter.png"));
 things.add(new Thing(50,550, "shoppingCounter.png"));
 things.add(new StarshipRobot(things.get(0), things.get(2), 3));
 things.add(new StarshipRobot(things.get(1), things.get(3), 5));
 things.add(new Basketball(50, 300));
 things.add(new Basketball(750, 300));
 // it is active and will accept mouse and keyboard input.
 this.danceShowOn = false;
 DancingBadgers.badgersCountMax = DancingBadgers.startDancePositions.length;

 DancingBadgers.randGen = new Random();
 // TODO complete the implementation of this method
 }

 /**
 * Callback method that draws and updates the application display window. This method runs in an
 * infinite loop until the program exits.
 */
 public void draw() {
 // set the background color and draw the background image to the center of the screen
 this.background(this.color(255, 218, 185));
 this.image(DancingBadgers.backgroundImage, 400, 300);

 // draw things, robots, and then badgers
 for (int i = 0; i < things.size(); i++)
 things.get(i).draw();
 }

 /**
 * Callback method called each time the user presses the mouse
 */
 public void mousePressed() {
 // traverse the list of things and start mousePressed()
 for(Thing x : things) {
 if(x instanceof Clickable)
 ((Clickable)x).mousePressed();
 }
 }

 /**
 * Callback method called each time the mouse is released
 */
 public void mouseReleased() {
 // traverse the list of things and start mouseReleased()
 for(Thing x : things) {
 if(x.isMouseOver() && x instanceof Clickable)
 ((Clickable) x).mouseReleased();
 }
 }


 /**
 * Callback method called each time the user presses a key
 */
 public void keyPressed() {

 switch (Character.toUpperCase(this.key)) {
 case 'B':
 if(!this.danceShowOn && this.badgersCount()<DancingBadgers.badgersCountMax) {
 things.add(new Badger(randGen.nextInt(this.width), randGen.nextInt(this.height), badgersDanceSteps));
 }
 break;
 case 'C':
 this.danceShowOn = false;
 for(int i = things.size()-1; i > 0; i--) {
 if(things.get(i) instanceof MovingThing) {
 things.remove(i);
 }
 }
 break;
 case 'D':
 this.danceShowOn = true;
 this.setStartDancePositions();
 for(Thing x : things) {
 if(x instanceof Badger) {
 ((Badger) x).startDancing();
 }
 }
 break;
 case 'R':
 if(!this.danceShowOn) {
 for(Thing x : things) {
 if(x instanceof Badger) {
 if(x.isMouseOver()) {
 things.remove(x);
 }
 }
 }
 }
 break;
 case 'S':
 this.danceShowOn = false;
 for(Thing x : things) {
 if(x instanceof Badger) {
 ((Badger) x).stopDancing();
 }
 }
 break;
 }
 }

 public int badgersCount() {
 int count = 0;
 for (Thing x : things) {
 if(x instanceof Badger) {
 count++;
 }
 }
 return count;
 }

 private void setStartDancePositions() {
 int count = 0;
 for(Thing badger : things) {
 if(badger instanceof Badger) {
 badger.x = DancingBadgers.startDancePositions[count][0];
 badger.y = DancingBadgers.startDancePositions[count][1];
 count++;
 }
 }
 }
}
