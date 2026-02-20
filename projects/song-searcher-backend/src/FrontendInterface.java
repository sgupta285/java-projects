import java.util.List;

public interface FrontendInterface {
 /**void initialize(BackendInterface backend, Scanner scanner);
 * Initializes the interface with BackendInterface and Scanner instances.
 */
 void startMainLoop();
 /**
 * Loads a data file into the application.
 *
 * @param filePath The path to the data file to be loaded.
 */
 boolean loadData(String filePath, boolean overWriteData);
 //parameters:
 //filePath: path to data file
 //overWriteData: true=overwrite data, false=append

 //return boolean: true=data loaded sucsessfully, false= unsucsessfully

 //command to list all songs that have a specific danceability score
 List<SongInterface> songsByDanceability(double danceabilityScore);
 //command that shows the average danceability score in the loaded dataset

 double averageDanceabilityMenu();
 /**
 * A method to handle the submenu and user interaction for displaying the
 * average danceability score of the loaded dataset. Should calculate and
 * display the average danceability score of the loaded songs.
 */

 void exitApplication();

 //When the user enters invalid input, instructive feedback about what they should enter is displayed.
 String handleInvalidInput(String userInput);
 //parameter: invalid input in String
 //return: message of the right way to enter input

}
