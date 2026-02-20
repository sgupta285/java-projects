/**
 * This class models a Twitter user
 */
public class User extends Object {

 // The username this User tweets under
 private String username;

 // The verified status of this User
 private boolean isVerified;

 /**
 * Constructs a new User object with a given username
 *
 * @param username - the username of this User
 * @throws IllegalArgumentException - if the given username contains an asterisk ("*") character, or
 * is null, or is blank
 */
 public User(String username) {
 if (username == null || username.isEmpty()) {
 throw new IllegalArgumentException("Username cannot be null or empty");
 }
 if (username.contains("*")) {
 throw new IllegalArgumentException("Username cannot contain an asterisk");
 }
 isVerified = false;
 this.username = username;
 }

 /**
 * Accesses the username of this User
 *
 * @return the username this User tweets under
 */
 public String getUsername() {
 return this.username;
 }

 /**
 * Determines whether the User is a verified user or not
 *
 * @return true if this User is verified
 */
 public boolean isVerified() {
 return isVerified ? true : false;
 }

 /**
 * Gives this User an asterisk
 */
 public void verify() {
 this.isVerified = true;
 }

 /**
 * Takes this User's asterisk away
 */
 public void revokeVerification() {
 this.isVerified = false;
 }

 /**
 * Creates a String representation of this User for display
 *
 * @return a String representation of this User as described above
 */
 @Override
 public String toString() {
 String verified = isVerified ? "*" : "";
 return "@" + this.username + verified;
 }
}