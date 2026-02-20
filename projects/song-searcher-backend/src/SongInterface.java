/**
 * This interface defines a single song and all of the properties
 * associated with the song
 */
interface SongInterface extends Comparable<SongInterface> {

/**

 // Constructor for Song object

 public Song(String artist, String title, int year, String genre, int danceabilityScore) {
 this.artist = artist;
 this.title = title;
 this.year = year;
 this.genre = genre;
 this.danceability = danceabilityScore;
 }

 (given there are variables defined for the class with those names)

 */

 /**
 * @return the artist of the song
 */
 public String getArtist();

 /**
 * @return the title of the song
 */
 public String getTitle();

 /**
 * @return the year the song was made
 */
 public int getYear();

 /**
 * @return the genre of the song
 */
 public String getGenre();

 /**
 * @return the danceability score of the song
 */
 public double getDanceabilityScore();
}
