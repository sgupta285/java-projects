// --== File Header Information ==--
// Name: Srijan Gupta
// Email: sgupta285@wisc.edu
// Group and Team: F12
// Group TA: BINWEI YAO
// Lecturer: Gary Dahl
// Notes to Grader:

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.FileNotFoundException;
import java.util.List;

public class BackendDeveloperTests {

 // Test to ensure exception is thrown for null file path
 @Test
 public void nullPathFileReadTest() {
 DijkstraGraph<String, Integer> graphForNullPathTest = new DijkstraGraph<>(new PlaceholderMap<>());
 BackendImplementation backendForNullPathTest = new BackendImplementation(graphForNullPathTest);

 // Asserting that FileNotFoundException is thrown for null file path
 Assertions.assertThrows(FileNotFoundException.class,
 () -> backendForNullPathTest.readData(null),
 "FileNotFoundException expected for null file path");
 }

 // Test for successful file read operation with a valid file path
 @Test
 public void validFileReadTest() {
 DijkstraGraph<String, Integer> graph = new DijkstraGraph<>(new PlaceholderMap<>());
 BackendImplementation backend = new BackendImplementation(graph);
 try {
 backend.readData("valid_network_data.dot");
 System.out.println("Test passed: No exception thrown for a valid file path");
 } catch (Exception e) {
 System.out.println("Exception thrown");
 }
 }

 @Test
 public void statsMatchTest() {
 DijkstraGraph<String, Integer> networkGraph = new DijkstraGraph<>(new PlaceholderMap<>());
 networkGraph.insertNode("Alice");
 networkGraph.insertNode("Bob");
 networkGraph.insertNode("Charlie");

 networkGraph.insertEdge("Alice", "Bob", 1);
 networkGraph.insertEdge("Bob", "Charlie", 1);

 BackendImplementation backendWithNetworkGraph = new BackendImplementation(networkGraph);

 // Verifying that the statistics returned from backend match the expected results
 String actualStats = backendWithNetworkGraph.getStats();
 String expectedStats = "Number of participants: 3\nNumber of friendships: 2\nAverage number of friends: 0.67";
 Assertions.assertEquals(expectedStats, actualStats, "Statistics should match the expected output");
 }

 // Test for invalid shortest path calculation
 @Test
 public void invalidShortestPathTest() {
 DijkstraGraph<String, Integer> socialGraph = new DijkstraGraph<>(new PlaceholderMap<>());
 // Preparing the graph with distinct nodes and a connecting edge
 socialGraph.insertNode("Member1");
 socialGraph.insertNode("Member2");

 socialGraph.insertEdge("Member1", "Member2", 1);

 BackendImplementation socialNetworkBackend = new BackendImplementation(socialGraph);

 // Asserting that an IllegalArgumentException is thrown for identical start and end points in path calculation
 IllegalArgumentException thrown = Assertions.assertThrows(
 IllegalArgumentException.class,
 () -> socialNetworkBackend.getDistanceBetween("Member1", "Member1"),
 "Identical start and end points should throw an IllegalArgumentException"
 );

 Assertions.assertNotNull(thrown, "Expected exception was not thrown");
 }

 // Test to verify shortest path calculation between two different nodes
 @Test
 public void validShortestPathTest() {
 DijkstraGraph<String, Integer> networkGraph = new DijkstraGraph<>(new PlaceholderMap<>());
 // Assembling a graph with various nodes and their connecting edges
 networkGraph.insertNode("UserA");
 networkGraph.insertNode("UserB");
 networkGraph.insertNode("Intermediary");

 networkGraph.insertEdge("UserA", "Intermediary", 1);
 networkGraph.insertEdge("Intermediary", "UserB", 1);

 BackendImplementation backendForNetwork = new BackendImplementation(networkGraph);

 // Testing the shortest path functionality between two users
 ClosestConnectionInterface<String> pathConnection = backendForNetwork.getDistanceBetween("UserA", "UserB");
 List<String> actualPath = pathConnection.getPathBetweenFriends();
 int numberOfFriendsInPath = pathConnection.numberOfIntermediaryFriends();

 // Validating the path and the number of intermediaries
 Assertions.assertEquals(List.of("UserA", "Intermediary", "UserB"), actualPath, "Path differs from expected route");
 Assertions.assertEquals(1, numberOfFriendsInPath, "Path should have one intermediary friend");
 }
}
