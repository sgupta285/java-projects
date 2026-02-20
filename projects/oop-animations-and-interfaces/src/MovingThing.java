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
import processing.core.PImage;
import processing.core.PApplet;

public class MovingThing extends Thing implements Comparable<MovingThing>{

 protected boolean isFacingRight; //indicates whether this MovingThing is facing right or not
 protected int speed; //movement speed of this MovingThing

 public MovingThing(float x, float y, int speed, String imageFilename) {
 super(x, y, imageFilename);
 this.speed = speed;
 this.isFacingRight = true;
 // TODO Auto-generated constructor stub
 }

 @Override
 public int compareTo(MovingThing o) {
 // TODO Auto-generated method stub
 if(this.speed>o.speed)
 return 1;
 else if (this.speed<o.speed)
 return -1;
 return 0;
 }


 @Override
 public void draw() {
 // draw this MovingThing at its current position
 processing.pushMatrix();
 processing.rotate(0.0f);
 processing.translate(x, y);
 if (!isFacingRight) {
 processing.scale(-1.0f, 1.0f);
 }
 processing.image(image(), 0.0f, 0.0f);
 processing.popMatrix();
 }

}
