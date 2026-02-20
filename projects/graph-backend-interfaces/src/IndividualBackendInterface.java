import java.io.IOException;

public interface IndividualBackendInterface {

 /**
 * Reads graph data from a specified file and constructs the graph.
 *
 * @param filePath The path to the DOT file containing the graph data.
 * @throws IOException If there is an error reading the file.
 */
 void readDataFromFile(String filePath) throws IOException;

 /**
 * Finds the closest connection (shortest path) between two participants in the social network.
 *
 * @param participant1 The starting participant.
 * @param participant2 The ending participant.
 * @return IShortestPathResult The result of the shortest path search.
 */
 IShortestPathResult getClosestConnection(String participant1, String participant2);

 /**
 * Generates a string with statistics about the dataset, including the number of nodes (participants),
 * the number of edges (friendships), and the average number of friends.
 *
 * @return A string containing the statistics.
 */
 String getStatistics();
}