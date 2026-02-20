import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class BackendInterfacePlaceholder implements BackendInterface {
 private IterableMultiKeyRBT<Integer> songDatabase;
 private List<SongInterface> listOfAllSongs;

 public BackendInterfacePlaceholder() {
 listOfAllSongs = new ArrayList<>();
 this.songDatabase = new IterableMultiKeyRBT<>();
 }
 public static void main(String[] args) {
 Scanner scanner = new Scanner(System.in);
 BackendInterfacePlaceholder backend = new BackendInterfacePlaceholder();
 FrontendClass frontend = new FrontendClass(backend, scanner);
 frontend.startMainLoop();
 }
 public boolean loadFile(String filePath) {
 try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
 String line;
 reader.readLine();
 while ((line = reader.readLine()) != null) {
 // Parse the CSV line and create Song objects
 String[] parts = line.split(",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)", -1);
 String title = parts[0].replaceAll("^\"|\"$", "");
 String artist = parts[1].replaceAll("^\"|\"$", "");
 String genre = parts[2].replaceAll("^\"|\"$", "");
 int year = Integer.parseInt(parts[3]);
 int danceability = Integer.parseInt(parts[6]);
 SongBD song = new SongBD(artist, title, year, genre, danceability);
 listOfAllSongs.add((SongInterface) song);
 // Insert the danceability into the songDatabase
 songDatabase.insertSingleKey(danceability);
 }
 return true;
 } catch (IOException e) {
 e.printStackTrace();
 return false;
 }
 }

 public double getAverageDanceability() {
 int totalDanceabilityScores = 0;
 int totalSongs = songDatabase.numKeys();
 if (totalSongs == 0) {
 return totalDanceabilityScores;
 }

 for (Integer danceabilityScore : songDatabase) {
 totalDanceabilityScores += danceabilityScore;
 }
 return (double)totalDanceabilityScores / totalSongs;
 }

 @Override
 public List<SongInterface> getSongsWithDanceabilityScore(int danceabilityScoreThreshold) {
 return null;
 }

 /**public List<SongBD> getSongsWithDanceabilityScore(int danceabilityScoreThreshold) {
 List<SongInterface> songs = new ArrayList<>();
 for (Integer danceability : songDatabase) {
 if (danceability >= danceabilityScoreThreshold) {
 songs.addAll(getSongsWithSpecificDanceability(danceability));
 }
 }
 return songs;
 }
 */

 private List<SongInterface> getSongsWithSpecificDanceability(int danceabilityScore) {
 List<SongInterface> result = new ArrayList<>();
 for (SongInterface song : listOfAllSongs) {
 if (((SongInterfacePlaceholder) song).getDanceabilityScore() == danceabilityScore) {
 result.add(song);
 }
 }
 return result;
 }
}