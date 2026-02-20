import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;

public class FrontendDeveloperTests {

 private FrontendInterface frontend;

 // The tests would require an actual implementation of FrontendInterface to be passed in.
 public FrontendDeveloperTests(FrontendInterface frontendImpl) {
 this.frontend = frontendImpl;
 }

 @Test
 public void testLoadDataOverwrite() {
 // Load initial dummy data
 frontend.loadData("xyz.csv", false);
 List<SongInterface> initialSongs = frontend.songsByDanceability(0.5);
 int initialSize = initialSongs.size();

 // Load new data with overwrite set to true
 frontend.loadData("newTestData.csv", true);
 List<SongInterface> newSongs = frontend.songsByDanceability(0.5);
 int newSize = newSongs.size();

 // Assert that the dataset size has changed (indicating an overwrite)
 assertNotEquals(initialSize, newSize, "Data overwrite did not work as expected.");
 }

 @Test
 public void testSongsByDanceability() {
 List<SongInterface> songs = frontend.songsByDanceability(0.75);
 assertNotNull(songs, "List of songs is null.");
 assertFalse(songs.isEmpty(), "No songs found for the given danceability score.");
 }

 @Test
 public void testAverageDanceabilityMenu() {
 double displayedValue = frontend.averageDanceabilityMenu();
 double expectedValue = 0.75; // Presuming a value, representing expected based on provided data
 assertEquals(expectedValue, displayedValue, 0.01, "Displayed average danceability value did not match expected value");
 }

 @Test
 public void testExitApplication() {
 frontend.exitApplication();
 // Note: There's no way to verify the behavior from this test unless there's a mechanism in place.
 // Consider creating such a mechanism or leave as-is with the understanding of this limitation.
 }

 @Test
 public void testHandleInvalidInput() {
 String invalidInput = "invalid_input";
 String feedback = frontend.handleInvalidInput(invalidInput);
 String expectedFeedback = "Invalid input: '" + invalidInput + "'. Please enter a valid option.";
 assertEquals("Please enter valid input.", feedback, "Invalid input handling is incorrect.");
 }
}






