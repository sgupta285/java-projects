// --== File Header Information ==--
// Name: Srijan Gupta
// Email: sgupta285@wisc.edu
// Group and Team: F12
// Group TA: BINWEI YAO
// Lecturer: Gary Dahl
// Notes to Grader: Used Flourian's Lecture Values

import java.util.List;

/**
 * Concrete implementation of ClosestConnectionInterface to handle shortest path data.
 */
public class ClosestConnectionImplementation implements ClosestConnectionInterface<String> {

 private List<String> intermediaryFriendList; // Holds the path of friends

 /**
 * Constructs a ClosestConnection object with a provided path.
 * @param path A list of friends forming the path.
 */
 public ClosestConnectionImplementation(List<String> path) {
 this.intermediaryFriendList = path;
 }

 /**
 * Retrieves the list of friends comprising the shortest path.
 * @return A List of String objects representing the friends in the path.
 */
 @Override
 public List<String> getPathBetweenFriends() {
 return intermediaryFriendList;
 }

 /**
 * Calculates the number of friends connecting two participants.
 * @return The count of intermediary friends, excluding start and end participants.
 */
 @Override
 public int numberOfIntermediaryFriends() {
 // Subtracting 2 to exclude the start and end participants
 return Math.max(intermediaryFriendList.size() - 2, 0);
 }
}
