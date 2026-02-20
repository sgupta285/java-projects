// --== File Header Information ==--
// Name: Srijan Gupta
// Email: sgupta285@wisc.edu
// Group and Team: F12
// Group TA: BINWEI YAO
// Lecturer: Gary Dahl
// Notes to Grader:

import java.io.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Backend implementation for a social networking application.
 */
public class BackendImplementation implements BackendInterface<String> {

 private DijkstraGraph<String, Integer> graph; // Graph representation

 /**
 * Constructor initializing the graph.
 * @param data Graph data structure.
 */
 public BackendImplementation(GraphADT<String, Integer> data) {
 this.graph = (DijkstraGraph<String, Integer>) data;
 }

 /**
 * Reads and processes graph data from a file.
 * @param filePath Path to the data file.
 * @throws FileNotFoundException if file not found at given path.
 */
 @Override
 public void readData(String filePath) throws FileNotFoundException {
 validateFilePath(filePath);
 processFile(filePath);
 }

 /**
 * Provides statistics about the social network.
 * @return Statistical data as a formatted string.
 */
 @Override
 public String getStats() {
 int nodeCount = graph.getNodeCount();
 int edgeCount = graph.getEdgeCount();
 double averageFriends = calculateAverageFriends(nodeCount, edgeCount);

 return formatStats(nodeCount, edgeCount, averageFriends);
 }

 /**
 * Finds the shortest path between two participants.
 * @param person1 The starting participant.
 * @param person2 The destination participant.
 * @return Closest connection details.
 * @throws IllegalArgumentException if identical participants are provided.
 */
 @Override
 public ClosestConnectionInterface<String> getDistanceBetween(String person1, String person2) {
 validateParticipants(person1, person2);
 return new ClosestConnectionImplementation(graph.shortestPathData(person1, person2));
 }

 // Private helper methods

 private void validateFilePath(String filePath) throws FileNotFoundException {
 if (filePath == null || filePath.isEmpty()) {
 throw new FileNotFoundException("File path is invalid.");
 }
 }

 private void processFile(String filePath) throws FileNotFoundException {
 try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
 String line;
 Pattern pattern = Pattern.compile("\"(.*?)\" -- \"(.*?)\";");
 while ((line = reader.readLine()) != null) {
 Matcher matcher = pattern.matcher(line);
 if (matcher.find()) {
 graph.insertNode(matcher.group(1));
 graph.insertNode(matcher.group(2));
 graph.insertEdge(matcher.group(1), matcher.group(2), 1);
 }
 }
 } catch (IOException e) {
 throw new FileNotFoundException("Error occurred while processing the file.");
 }
 }

 private double calculateAverageFriends(int nodeCount, int edgeCount) {
 return nodeCount > 0 ? (double) edgeCount / nodeCount : 0;
 }

 private void validateParticipants(String person1, String person2) {
 if (person1.equals(person2)) {
 throw new IllegalArgumentException("Participants cannot be the same.");
 }
 }

 private String formatStats(int nodeCount, int edgeCount, double averageFriends) {
 return String.format("Number of participants: %d\nNumber of friendships: %d\nAverage number of friends: %.2f",
 nodeCount, edgeCount, averageFriends);
 }
}
