import java.util.List;

/**
 * Defines the contract for retrieving the shortest path details in a social network.
 * @param <T> The type of participant identifier (e.g., name, ID).
 */
public interface ClosestConnectionInterface<T> {

 /**
 * Retrieves the sequence of friends forming the shortest path between two participants.
 * @return A List of T, representing friends in the path.
 */
 List<T> getPathBetweenFriends();

 /**
 * Calculates the count of friends bridging the gap between two participants.
 * @return The total number of intermediary friends.
 */
 int numberOfIntermediaryFriends();
}

