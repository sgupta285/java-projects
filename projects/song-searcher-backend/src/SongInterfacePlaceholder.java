/**
 * This class acts as a placeholder for SongInterface
 */
public class SongInterfacePlaceholder implements SongInterface {

 private String artist;
 private String title;
 private int year;
 private String genre;
 private int danceabilityScore;



 public SongInterfacePlaceholder(String artist, String title, int year, String genre, int danceabilityScore) {
 this.artist = artist;
 this.title = title;
 this.year = year;
 this.genre = genre;
 this.danceabilityScore = danceabilityScore;
 }

 /**
 * @return the artist of the song
 */
 public String getArtist() {
 return artist;
 }

 /**
 * @return the title of the song
 */
 public String getTitle() {
 return title;
 }

 /**
 * @return the year the song was made
 */
 public int getYear() {
 return year;
 }

 /**
 * @return the genre of the song
 */
 public String getGenre() {
 return genre;
 }

 /**
 * @return the danceability score of the song
 */
 public double getDanceabilityScore() {
 return danceabilityScore;
 }

 @Override
 public int compareTo(SongInterface o) {
 return 0;
 }
}