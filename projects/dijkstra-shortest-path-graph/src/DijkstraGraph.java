// --== File Header Information ==--
// Name: Srijan Gupta
// Email: sgupta285@wisc.edu
// Group and Team: F12
// Group TA: BINWEI YAO
// Lecturer: Gary Dahl
// Notes to Grader: Used Flourian's Lecture Values

import org.junit.Test;
import org.junit.jupiter.api.Assertions;

import java.util.PriorityQueue;
import java.util.List;
import java.util.LinkedList;
import java.util.NoSuchElementException;

/**
 * This class extends the BaseGraph data structure with additional methods for
 * computing the total cost and list of node data along the shortest path
 * connecting a provided starting to ending nodes. This class makes use of
 * Dijkstra's shortest path algorithm.
 */
public class DijkstraGraph<NodeType, EdgeType extends Number>
 extends BaseGraph<NodeType, EdgeType>
 implements GraphADT<NodeType, EdgeType> {

 /**
 * While searching for the shortest path between two nodes, a SearchNode
 * contains data about one specific path between the start node and another
 * node in the graph. The final node in this path is stored in its node
 * field. The total cost of this path is stored in its cost field. And the
 * predecessor SearchNode within this path is referened by the predecessor
 * field (this field is null within the SearchNode containing the starting
 * node in its node field).
 *
 * SearchNodes are Comparable and are sorted by cost so that the lowest cost
 * SearchNode has the highest priority within a java.util.PriorityQueue.
 */
 protected class SearchNode implements Comparable<SearchNode> {
 public Node node;
 public double cost;
 public SearchNode predecessor;

 public SearchNode(Node node, double cost, SearchNode predecessor) {
 this.node = node;
 this.cost = cost;
 this.predecessor = predecessor;
 }

 public int compareTo(SearchNode other) {
 if (cost > other.cost)
 return +1;
 if (cost < other.cost)
 return -1;
 return 0;
 }
 }

 /**
 * Constructor that sets the map that the graph uses.
 * @param map the map that the graph uses to map a data object to the node
 * object it is stored in
 */
 public DijkstraGraph(MapADT<NodeType, Node> map) {
 super(map);
 }

 /**
 * This helper method creates a network of SearchNodes while computing the
 * shortest path between the provided start and end locations. The
 * SearchNode that is returned by this method is represents the end of the
 * shortest path that is found: it's cost is the cost of that shortest path,
 * and the nodes linked together through predecessor references represent
 * all of the nodes along that shortest path (ordered from end to start).
 *
 * @param start the data item in the starting node for the path
 * @param end the data item in the destination node for the path
 * @return SearchNode for the final end node within the shortest path
 * @throws NoSuchElementException when no path from start to end is found
 * or when either start or end data do not correspond to a graph node
 */
 protected SearchNode computeShortestPath(NodeType start, NodeType end) throws NoSuchElementException {
 // Check for the existence of the start node in the graph
 if (!this.containsNode(start)) {
 throw new NoSuchElementException("START NODE NOT FOUND!!");
 }
 // Check for the existence of the end node in the graph
 if (!this.containsNode(end)) {
 throw new NoSuchElementException("END NODE NOT FOUND!!");
 }
 Node current = this.nodes.get(start);
 // Initialize a priority queue to store potential nodes for the shortest path
 PriorityQueue<SearchNode> frontier = new PriorityQueue<SearchNode>();
 // Hash map to track visited nodes and their corresponding SearchNode objects
 PlaceholderMap<NodeType, SearchNode> visitedNodes = new PlaceholderMap<NodeType, SearchNode>();
 // Mark the source node as visited
 visitedNodes.put(start, new SearchNode(current, 0, null));
 // Process all adjacent nodes of the source node
 for (Edge edge : current.edgesLeaving) {
 SearchNode previousNode = visitedNodes.get(edge.predecessor.data);
 SearchNode adjacentNode = new SearchNode(this.nodes.get(edge.successor.data),
 previousNode.cost + (Integer) edge.data, previousNode);
 frontier.add(adjacentNode);
 }
 while (!frontier.isEmpty()) {
 // Extract the node with the lowest cost
 SearchNode leastCostNode = frontier.poll();
 // Add new nodes to the visited list if not already visited
 if (!visitedNodes.containsKey(leastCostNode.node.data)) {
 current = leastCostNode.node;
 visitedNodes.put(current.data, leastCostNode);
 // Explore adjacent nodes of the current node
 for (Edge edge : current.edgesLeaving) {
 SearchNode previousNode = visitedNodes.get(edge.predecessor.data);
 SearchNode adjacentNode = new SearchNode(this.nodes.get(edge.successor.data),
 previousNode.cost + (Integer)edge.data, previousNode);
 frontier.add(adjacentNode);
 }
 }
 }
 // Throw an exception if no path exists from source to destination
 if (!visitedNodes.containsKey(end)) {
 throw new NoSuchElementException("NO PATH FOUND BETWEEN SOURCE AND DESTINATION");
 }
 return visitedNodes.get(end);
 }

 /**
 * Returns the list of data values from nodes along the shortest path
 * from the node with the provided start value through the node with the
 * provided end value. This list of data values starts with the start
 * value, ends with the end value, and contains intermediary values in the
 * order they are encountered while traversing this shorteset path. This
 * method uses Dijkstra's shortest path algorithm to find this solution.
 *
 * @param start the data item in the starting node for the path
 * @param end the data item in the destination node for the path
 * @return list of data item from node along this shortest path
 */
 public List<NodeType> shortestPathData(NodeType start, NodeType end) throws NoSuchElementException {
 SearchNode currentNode = null;
 // Utilize the protected helper method to calculate the shortest path and handle exceptions
 try {
 currentNode = computeShortestPath(start, end);
 } catch (NoSuchElementException e) {
 throw new NoSuchElementException("Pathfinding Error: " + e.getMessage());
 }
 // Initialize a LinkedList to store the nodes forming the shortest path
 List<NodeType> path = new LinkedList<NodeType>();
 path.add(end);
 while (currentNode.predecessor != null) {
 path.add(0, currentNode.predecessor.node.data);
 currentNode = currentNode.predecessor;
 }
 return path;
 }

 /**
 * Returns the cost of the path (sum over edge weights) of the shortest
 * path freom the node containing the start data to the node containing the
 * end data. This method uses Dijkstra's shortest path algorithm to find
 * this solution.
 *
 * @param start the data item in the starting node for the path
 * @param end the data item in the destination node for the path
 * @return the cost of the shortest path between these nodes
 */
 public double shortestPathCost(NodeType start, NodeType end) throws NoSuchElementException {
 // Calculate the cost of the shortest path using the protected helper method; handle exceptions appropriately
 try {
 return computeShortestPath(start, end).cost;
 } catch (NoSuchElementException e) {
 throw new NoSuchElementException("Path Cost Calculation Error: " + e.getMessage());
 }
 }


 @Test
 public void test1() {

 //creating graph
 DijkstraGraph<String,Integer> graph = new DijkstraGraph<>(new PlaceholderMap<>());
 graph.insertNode("A");
 graph.insertNode("B");
 graph.insertNode("C");
 graph.insertNode("D");
 graph.insertNode("E");
 graph.insertNode("F");
 graph.insertNode("G");
 graph.insertNode("H");

 graph.insertEdge("A", "B", 4);
 graph.insertEdge("A","C",2);
 graph.insertEdge("A", "E", 15);
 graph.insertEdge("B", "E", 10);
 graph.insertEdge("B", "D", 1);
 graph.insertEdge("C", "D", 5);
 graph.insertEdge("D", "E", 3);
 graph.insertEdge("D", "F", 0);
 graph.insertEdge("F", "D", 2);
 graph.insertEdge("F", "H", 4);
 graph.insertEdge("G", "H", 4);

 //checking the shortestDataCost and shortestDataPath when travelling from A to D.
 //The shortest path is A-B-D because the cost for A-B-D is least.
 Assertions.assertEquals(5.0, graph.shortestPathCost("A", "D"));
 Assertions.assertEquals("[A, B, D]", graph.shortestPathData("A", "D").toString());


 }
 /**
 * This method is designed to test whether the functions within this class correctly provide
 * the shortest path cost and the data for the shortest path when varying start
 * and end nodes are used.
 */

 @Test
 public void test2() {
 //creating graph
 DijkstraGraph<String, Integer> graph = new DijkstraGraph<>(new PlaceholderMap<>());
 graph.insertNode("A");
 graph.insertNode("B");
 graph.insertNode("C");
 graph.insertNode("D");
 graph.insertNode("E");
 graph.insertNode("F");
 graph.insertNode("G");
 graph.insertNode("H");

 graph.insertEdge("A", "B", 4);
 graph.insertEdge("A","C",2);
 graph.insertEdge("A", "E", 15);
 graph.insertEdge("B", "E", 10);
 graph.insertEdge("B", "D", 1);
 graph.insertEdge("C", "D", 5);
 graph.insertEdge("D", "E", 3);
 graph.insertEdge("D", "F", 0);
 graph.insertEdge("F", "D", 2);
 graph.insertEdge("F", "H", 4);
 graph.insertEdge("G", "H", 4);

 //checking the shortestDataCost and shortestDataPath from C to H.
 //The shortest path is C-D-F-H and it's cost is 11.
 Assertions.assertEquals(9, graph.shortestPathCost("C", "H"));
 Assertions.assertEquals("[C, D, F, H]", graph.shortestPathData("C", "H").toString());

 }
 /**
 * This testing method is intended to verify if the method appropriately throws a NoSuchElementException
 * in cases where the nodes being searched for a path exist in the graph, but there is no sequence
 * of directed edges that establish a connection from the start node to the end node.
 */

 @Test
 public void test3() {
 //creating graph
 DijkstraGraph<String,Integer> graph = new DijkstraGraph<>(new PlaceholderMap<>());
 graph.insertNode("A");
 graph.insertNode("B");
 graph.insertNode("C");
 graph.insertNode("D");
 graph.insertNode("E");
 graph.insertNode("F");
 graph.insertNode("G");
 graph.insertNode("H");

 graph.insertEdge("A", "B", 4);
 graph.insertEdge("A","C",2);
 graph.insertEdge("A", "E", 15);
 graph.insertEdge("B", "E", 10);
 graph.insertEdge("B", "D", 1);
 graph.insertEdge("C", "D", 5);
 graph.insertEdge("D", "E", 3);
 graph.insertEdge("D", "F", 0);
 graph.insertEdge("F", "D", 2);
 graph.insertEdge("F", "H", 4);
 graph.insertEdge("G", "H", 4);
 //throwing an exception because there is no directed path to G
 Assertions.assertThrows(NoSuchElementException.class, () -> graph.computeShortestPath("A"
 , "G"));

 }
}
