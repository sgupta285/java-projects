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
///////////////////////////////////////////////////////////////////////////////
import java.io.File;
import processing.core.PApplet;
import processing.core.PImage;

/**
 * This class models a Badger object in the P03 Dancing Badgers programming 
 *
 */
public class Badger extends MovingThing implements Clickable {


 // badger's identification fields

 // Fields defined to draw the badger in the application display window
 /**
 * PApplet object that represents the display window
 */

 private DanceStep[] danceSteps; //array storing this Badger's dance show steps

 private boolean isDancing; // indicates whether this badger is dancing or not

 /**
 * indicates whether the badger is being dragged or not
 */
 private boolean isDragging; // indicates whether the badger is being dragged or not

 /**
 * old x-position of the mouse
 */
 private static int oldMouseX; // old x-position of the mouse

 /**
 * old y-position of the mouse
 */
 private static int oldMouseY; // old y-position of the mouse

 private int stepIndex; //index position of the current dance step of this badger

 private float[] nextDancePosition;

 /**
 * Creates a new badger object positioned at the center of the display window
 *
 */
 public Badger(float x, float y, DanceStep[] danceSteps) {
 super(x, y, 2, "badger.png");
 this.danceSteps = danceSteps;
 this.isDancing = false;
 this.isDragging = false;
 this.stepIndex = 1;
 this.nextDancePosition = new float[2];

 }

 private void dance() {
 if(this.makeMoveDance()) {
 this.nextDancePosition = danceSteps[stepIndex].getPositionAfter(nextDancePosition[0], nextDancePosition[1]);
 this.stepIndex = (this.stepIndex+1)%danceSteps.length;
 }
 }

 /**
 * Draws this badger to the display window. It sets also its position to the mouse position if
 * this badger is being dragged (i.e. if its isDragging field is set to true).
 */
 public void draw() {
 // if the badger is dragging, set its position to the mouse position
 if (this.isDragging)
 drag();
 if (this.isDancing)
 dance();

 // draw the badger at its current position
 super.draw();

 }

 /**
 * Checks whether this badger is being dragged
 *
 * @return true if the badger is being dragged, false otherwise
 */
 public boolean isDragging() {
 return isDragging;
 }

 private boolean makeMoveDance() {
 float dx = nextDancePosition[0] - this.x; // x-move towards destination
 float dy = nextDancePosition[1] - this.y; // y-move towards destination
 int d = (int) Math.sqrt(dx * dx + dy * dy); // distance to destination
 if (d != 0) { // move!
 this.x += speed * dx / d;
 this.y += speed * dy / d;
 }
 if(nextDancePosition[0]>this.x)
 this.isFacingRight = true;
 else
 this.isFacingRight = false;

 dx = nextDancePosition[0] - this.x; // x-move towards destination
 dy = nextDancePosition[1] - this.y; // y-move towards destination
 d = (int) Math.sqrt(dx * dx + dy * dy); // distance to destination

 if(d<(speed*2))
 return true;
 return false;
 }

 /**
 * Helper method to drag this Badger object to follow the mouse moves
 *
 */
 private void drag() {

 int dx = processing.mouseX - oldMouseX;
 int dy = processing.mouseY - oldMouseY;
 x+=dx;
 y+=dy;

 if(x > 0)
 x = Math.min(x, processing.width);
 else
 x = 0;
 if(y > 0)
 y = Math.min(y, processing.height);
 else
 y = 0;
 oldMouseX = processing.mouseX;
 oldMouseY = processing.mouseY;
 }


 public void startDancing() {
 this.isDancing = true;
 stopDragging();
 this.stepIndex =0;
 nextDancePosition= danceSteps[stepIndex].getPositionAfter(x,y);

 }

 public void stopDancing() {
 this.isDancing = false;
 }
 /**
 * Starts dragging this badger
 *
 */
 public void startDragging() {
 oldMouseX = processing.mouseX;
 oldMouseY = processing.mouseY;
 this.isDragging = true;
 drag();
 }

 /**
 * Stops dragging this Badger object
 *
 */
 public void stopDragging() {
 this.isDragging = false;
 }

 @Override
 public void mousePressed() {
 if(this.isMouseOver()&&!this.isDancing) {
 this.startDragging();
 }

 }

 @Override
 public void mouseReleased() {
 this.stopDragging();
 }

}

