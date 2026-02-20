import java.util.List;
public interface BackendClass {

 /**
 * Getter method for the path as a list of intermediary friends between two participants.
 *
 * @return List of intermediary friends in the shortest path.
 */
 List<String> getPath();

 /**
 * Getter method for the number of intermediary friends in the shortest path.
 *
 * @return Number of intermediary friends that connect the two participants.
 */
 int getNumberOfIntermediaries();
}