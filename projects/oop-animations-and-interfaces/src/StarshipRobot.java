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
 * This class models Starship Robot objects delivering food to badger fans
 *
 */
public class StarshipRobot extends MovingThing {
 /**
 * source point of this StarshipRobot at its current journey delivering food to badgers
 */
 private Thing source; // source point of this StarshipRobot at its current journey
 /**
 * destination point of this StarshipRobot at its current journey delivering food to badgers
 */
 private Thing destination; // destination point of this StarshipRobot at its current journey

 /**
 * Creates a new StarshipRobot and sets its source, destination, and speed. The (x,y) position of
 * this StarshipRobot is set to the (x,y) position of source.
 *
 * @param source Thing object representing the start point of this StarshipRobot
 * @param destination Thing object representing the destination point of this StarshipRobot
 * @param speed movement speed of this StarshipRobot
 */
 public StarshipRobot(Thing source, Thing destination, int speed) {
 super(source.x, source.y, speed, "starshipRobot.png");
 this.source = source;
 this.destination = destination;
 if(source.x<destination.x)
 this.isFacingRight = true;
 else
 this.isFacingRight = false;
 }

 /**
 * Draws this StarshipRobot to the display window while it is in action delivering food
 */
 @Override
 public void draw() {
 this.go();
 super.draw();
 }

 /**
 * Checks whether this StarshipRobot is over a specific Thing
 *
 * @param thing a given Thing object
 * @return true if this StarshipRobot is over the Thing object passed as input, otherwise, returns
 * false.
 */
 public boolean isOver(Thing thing) {
 // (x1 < x4) && (x3 < x2) && (y1 < y4) && (y3 < y2)
 float x1 = x - this.image().width / 2;
 float x2 = x + this.image().width / 2;
 float y1 = y - this.image().height / 2;
 float y2 = y + this.image().height / 2;

 float x3 = thing.x - thing.image().width / 2;
 float x4 = thing.x + thing.image().width / 2;
 float y3 = thing.y - thing.image().height / 2;
 float y4 = thing.y + thing.image().height / 2;

 return (x1 < x4) && (x3 < x2) && (y1 < y4) && (y3 < y2);
 }

 /**
 * Helper method to move this StarshipRobot towards its destination
 */
 private void moveTowardsDestination() {
 float dx = destination.x - this.x; // x-move towards destination
 float dy = destination.y - this.y; // y-move towards destination
 int d = (int) Math.sqrt(dx * dx + dy * dy); // distance to destination
 if (d != 0) { // move!
 this.x += speed * dx / d;
 this.y += speed * dy / d;
 }
 }

 /**
 * Implements the action of this StarshipRobot. By default, an StarshipRobot object moves
 * back-and-forth between its source and destination.
 */
 public void go() {
 moveTowardsDestination();
 // switch source and destination if this StarshipRobot reached its destination
 if (this.isOver(this.destination)) {
 Thing d = destination;
 destination = source;
 source = d;
 if(this.isFacingRight)
 this.isFacingRight = false;
 else
 this.isFacingRight = true;
 }

 }
}

