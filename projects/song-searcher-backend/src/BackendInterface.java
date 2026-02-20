import java.util.List;

/**
 * This interface defines the Red Black Tree data structure that will
 * sort all the songs
 */
public interface BackendInterface {

 //public BackendInterface(IterableMultiKeySortedCollectionInterface<SongInterface> collectionInterface);

 /**
 * @param filePath the file path of the song dataset (CSV file)
 * @return true if the file has been successfully loaded
 */
 public boolean loadFile(String filePath);

 /**
 * @return the average danceability score of all of the songs in the database
 */
 public double getAverageDanceability();

 /**
 * @param danceabilityScoreThreshold the minimum danceability score
 * @return a list of songs whose danceability score is at or above the input score
 */
 public List<SongInterface> getSongsWithDanceabilityScore(int danceabilityScoreThreshold);
}


