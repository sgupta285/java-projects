public class SongBD {
 private String artist;
 private String title;
 private int year;
 private String genre;
 private int danceabilityScore;

 public SongBD(String artist, String title, int year, String genre, int danceabilityScore) {
 this.artist = artist;
 this.title = title;
 this.year = year;
 this.genre = genre;
 this.danceabilityScore = danceabilityScore;
 }
 // Getters
 public String getArtist() {
 return artist;
 }

 public String getTitle() {
 return title;
 }

 public int getYear() {
 return year;
 }

 public String getGenre() {
 return genre;
 }

 public int getDanceabilityScore() {
 return danceabilityScore;
 }

 // Optionally, add setters if you wish to modify song attributes after creation.
 // For now, I'm assuming immutability of songs, so not adding setters.

 @Override
 public String toString() {
 return "SongBD{" +
 "artist='" + artist + '\'' +
 ", title='" + title + '\'' +
 ", year=" + year +
 ", genre='" + genre + '\'' +
 ", danceabilityScore=" + danceabilityScore +
 '}';
 }
}

 // Add getters, setters, and other methods as needed.


