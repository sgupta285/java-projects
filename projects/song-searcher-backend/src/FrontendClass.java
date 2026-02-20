import java.util.List;
import java.util.Scanner;

public class FrontendClass implements FrontendInterface {

 private BackendInterface backend;
 private Scanner scanner;

 public FrontendClass(BackendInterfacePlaceholder backend, Scanner scanner) {
 this.backend = backend;
 this.scanner = scanner;
 }

 @Override
 public void startMainLoop() {
 while (true) {
 System.out.println("Enter your choice:");
 String userInput = scanner.nextLine();

 switch (userInput) {
 case "load":
 promptForLoadData();
 break;
 case "list":
 songsByDanceability(promptForDanceabilityScore());
 break;
 case "average":
 averageDanceabilityMenu();
 break;
 case "exit":
 exitApplication();
 return;
 default:
 System.out.println(handleInvalidInput(userInput));
 }
 }
 }

 @Override
 public boolean loadData(String filePath, boolean overWriteData) {
 return backend.loadFile(filePath); // Assuming the BackendPlaceholder loadFile method doesn't take a boolean for overwriting
 }

 private void promptForLoadData() {
 System.out.print("Enter file path: ");
 String filePath = scanner.nextLine();
 System.out.print("Overwrite existing data? (yes/no): ");
 boolean overWriteData = scanner.nextLine().trim().equalsIgnoreCase("yes");
 boolean dataLoaded = loadData(filePath, overWriteData);

 if (dataLoaded) {
 System.out.println("Data loaded successfully.");
 } else {
 System.err.println("Failed to load data.");
 }
 }

 private int promptForDanceabilityScore() {
 System.out.print("Enter danceability score: ");
 return Integer.parseInt(scanner.nextLine());
 }

 @Override
 public List<SongInterface> songsByDanceability(double danceabilityScore) {
 List<SongInterface> songs = backend.getSongsWithDanceabilityScore((int) danceabilityScore);
 if (!songs.isEmpty()) {
 for (SongInterface song : songs) {
 System.out.println(song.getTitle());
 }
 } else {
 System.out.println("No songs found matching the criteria.");
 }
 return songs; // Now returns the list as required by the interface
 }

 @Override
 public double averageDanceabilityMenu() {
 double averageDanceability = backend.getAverageDanceability();
 System.out.println("Average Danceability Score: " + averageDanceability);
 return averageDanceability;
 }

 @Override
 public void exitApplication() {
 System.out.println("Exiting the application.");
 System.exit(0);
 }

 @Override
 public String handleInvalidInput(String userInput) {
 return "Invalid input: '" + userInput + "'. Please enter a valid option.";
 }
}


