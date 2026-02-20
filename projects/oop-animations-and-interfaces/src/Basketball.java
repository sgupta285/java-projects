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
import processing.core.PApplet;

public class Basketball extends Thing implements Clickable {

 public float rotation; //Defines the rotation angle in radians that this Basketball object make when clicked.
 private int rotations; //Total number of rotations this Basketball object has made since it was created.
 public Basketball(float x, float y) {
 super(x, y, "basketball.png");
 this.rotations = 0; //total spins
 this.rotation = PApplet.PI/2; //angular position
 }

 public void draw() {
 // draw this rotating Basketball object at its current position
 processing.pushMatrix();
 processing.translate(x, y);
 processing.rotate(this.rotations * rotation);
 processing.image(image(), 0.0f, 0.0f);
 processing.popMatrix();
 }

 @Override
 public void mousePressed() {
 if(this.isMouseOver()) {
 //System.out.println(this.rotations);
 this.rotate();
 }
 }

 @Override
 public void mouseReleased() {/*do nothing*/}

 public void rotate() {
 this.rotations++;
 }

}
