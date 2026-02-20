//////////////// FILE HEADER (INCLUDE IN EVERY FILE) //////////////////////////
//
// Title: PO10
// Course: Spring 2023
//
// Author: Srijan Gupta
// Email: sgupta285@wisc.edu
// Lecturer: Hobbes Legault
//
//////////////////// PAIR PROGRAMMERS COMPLETE THIS SECTION ///////////////////
//
// Partner Name: NONE
// Partner Email: NONE
// Partner Lecturer's Name: - None
//
// VERIFY THE FOLLOWING BY PLACING AN X NEXT TO EACH TRUE STATEMENT:
// _X_ Write-up states that pair programming is allowed for this .
// _X_ We have both read and understand the course Pair Programming Policy.
// _X_ We have registered our team prior to the team registration deadline.
//
///////////////////////// ALWAYS CREDIT OUTSIDE HELP //////////////////////////
//
// Persons: NONE
// Online Sources: NONE
//
///////////////////////////////////////////////////////////////////////////////
import java.util.Arrays;
import java.util.NoSuchElementException;

/**
 * This is a Utility class which contains tester methods to ensure the correctness of the
 * implementation of the main operations defined in spring 2023 p10 Priority Care.
 *
 */
public class PriorityCareTester {

 /**
 * Tests whether compareTo() method implemented in PatientRecord returns a positive integer when a
 * higher triage level is compared to a lower triage level, regardless of patient order of
 * arrival. Similarly, this method tests whether compareTo() method implemented in PatientRecord
 * returns a negative integer when a lower triage level is compared to a higher triage level,
 * regardless of patient order of arival.
 *
 * @return true if the tester verifies a correct functionality and false if at least one bug is
 * detected
 * @see PatientRecord#compareTo(PatientRecord)
 */
 public static boolean testPatientRecordCompareToDifferentTriage() {

 PatientRecord.resetCounter();

 PatientRecord p1 = new PatientRecord('M', 23, TriageLevel.RED);
 PatientRecord p2 = new PatientRecord('X', 45, TriageLevel.YELLOW);

 if (p2.compareTo(p1) >= 1 && p1.compareTo(p2) <= -1) {
 return true;
 }
 return false;
 }

 /**
 * Tests whether patients in the same triage level are compared based on their order of arrival.
 * Patients of the same triage level with a lower arrival number compared to patients with a
 * higher arrival number should return a negative integer. The reverse situation should return a
 * positive integer.
 *
 * @return true if the tester verifies a correct functionality and false if at least one bug is
 * detected
 * @see PatientRecord#compareTo(PatientRecord)
 */
 public static boolean testPatientRecordCompareToSameTriageDifferentArrival() {

 PatientRecord.resetCounter();

 PatientRecord p1 = new PatientRecord('M', 82, TriageLevel.RED);
 PatientRecord p2 = new PatientRecord('X', 47, TriageLevel.RED);

 if (p1.compareTo(p2) <= -1 && p2.compareTo(p1) >= 1) {
 return true;
 }
 return false;
 }

 /**
 * Tests whether patients in the same triage level and with the same order of arrival are equal
 * (compareTo should return 0). Even though this case will not be possible in your priority queue,
 * it is required for testing the full functionality of the compareTo() method. Hint: you will
 * need to use the resetCounter() to create equivalent PatientRecords.
 *
 * @return true if the tester verifies a correct functionality and false if at least one bug is
 * detected
 * @see PatientRecord#compareTo(PatientRecord)
 */
 public static boolean testPatientRecordCompareToSameTriageSameArrival() {
 PatientRecord.resetCounter();
 PatientRecord p1 = new PatientRecord('M', 17, TriageLevel.RED);
 PatientRecord.resetCounter();
 PatientRecord p2 = new PatientRecord('X', 75, TriageLevel.RED);


 if (p1.compareTo(p2) == 0) {
 return true;
 }
 return false;

 }

 /**
 * Tests the functionality of the constructor for PriorityCareAdmissions Should implement at least
 * the following tests:
 * <p>
 * - Calling the PriorityCareAdmissions with an invalid capacity should throw an
 * IllegalArgumentException - Calling the PriorityCareAdmissions with a valid capacity should not
 * throw any errors, and should result in a new PriorityCareAdmissions which is empty, has size 0,
 * a capacity equal to the capacity that was passed as a parameter.
 *
 * @return true if the constructor of PriorityCareAdmissions functions properly, false otherwise
 * @see PriorityCareAdmissions#PriorityCareAdmissions(int)
 */
 public static boolean testConstructor() {

 // Checking for exception
 PatientRecord.resetCounter();

 try {
 PriorityCareAdmissions queue = new PriorityCareAdmissions(0);
 return false;
 } catch (IllegalArgumentException e) {

 }
 // Checking for a normal case1
 try {
 PriorityCareAdmissions queue = new PriorityCareAdmissions(6);

 if (!(queue.capacity() == 6)) {
 return false;
 }
 if (!(queue.size() == 0)) {
 return false;
 }
 if (!(queue.isEmpty())) {
 return false;
 }

 } catch (Exception e) {
 return false;
 }
 return true; // default return statement added to resolve compiler errors
 }


 /**
 * Tests the functionality of peek() method by calling peek on an empty queue and verifying it
 * throws a NoSuchElementException.
 *
 * @return true if PriorityCareAdmissions.peek() exhibits expected behavior, false otherwise.
 */
 public static boolean testPeekEmpty() {

 try {
 PriorityCareAdmissions queue = new PriorityCareAdmissions(7);
 queue.peek();
 } catch (NoSuchElementException e) {

 } catch (Exception e) {
 return false;
 }

 return true;
 }

 /**
 * Tests the functionality of peek() method by calling peek on a non-empty queue and verifying it
 * 1) returns the PatientRecord having the highest priority (the minimum) and 2) does not remove
 * the PatientRecord from the queue.
 *
 * @return true if the tester verifies a correct functionality and false if at least one bug is
 * detected
 */
 public static boolean testPeekNonEmpty() {

 PatientRecord.resetCounter();

 PriorityCareAdmissions patientQ = new PriorityCareAdmissions(10);
 // Creating PatientRecord objects
 PatientRecord patient1 = new PatientRecord('X', 17, TriageLevel.RED);
 PatientRecord patient2 = new PatientRecord('F', 23, TriageLevel.GREEN);
 PatientRecord patient3 = new PatientRecord('F', 53, TriageLevel.YELLOW);
 PatientRecord patient4 = new PatientRecord('F', 65, TriageLevel.GREEN);
 PatientRecord patient5 = new PatientRecord('X', 76, TriageLevel.YELLOW);
 // Adding the patients
 patientQ.addPatient(patient1);
 patientQ.addPatient(patient2);
 patientQ.addPatient(patient3);
 patientQ.addPatient(patient4);
 patientQ.addPatient(patient5);
 PatientRecord patient6[] = {patient1, patient5, patient3, patient4, patient2, null, null, null, null, null};
 PatientRecord patient7[] = patientQ.arrayHeapCopy();

 PatientRecord peekedPatient = patientQ.peek();

 if (!(Arrays.deepEquals(patient6, patient7))) {
 return false;
 }

 if (!(5 == patientQ.size())) {
 return false;
 }
 PatientRecord.resetCounter();
 PatientRecord toCompare = new PatientRecord('X', 17, TriageLevel.RED);
 if (!(peekedPatient.compareTo(toCompare) == 0)) {
 return false;
 }

 return true;
 }

 /**
 * Tests the functionality of addPatient() method by calling addPatient() on an empty queue and
 * ensuring the method 1) adds the PatientRecord and 2) increments the size.
 *
 * @return true if PriorityCareAdmissions.addPatient() exhibits expected behavior, false
 * otherwise.
 */
 public static boolean testAddPatientEmpty() {
 PatientRecord.resetCounter();

 // TODO complete the implementation of this tester method
 PriorityCareAdmissions patientQ = new PriorityCareAdmissions(10);
 // Creating PatientRecord objects
 PatientRecord patient1 = new PatientRecord('X', 24, TriageLevel.RED);

 // Adding the patients
 patientQ.addPatient(patient1);

 PatientRecord patient2[] = {patient1, null, null, null, null, null, null, null, null, null};
 PatientRecord patient3[] = patientQ.arrayHeapCopy();

 if (!(Arrays.deepEquals(patient2, patient3))) {
 return false;
 }

 if (!(1 == patientQ.size())) {
 return false;
 }

 return true;
 }


 /**
 * Tests the functionality of addPatient() method by calling addPatient() on a non-empty queue and
 * ensuring the method 1) adds the PatientRecord at the proper position and 2) increments the
 * size. Try add at least 5 PatientRecords.
 *
 * @return true if PriorityCareAdmissions.addPatient() exhibits expected behavior, false otherwise
 */
 public static boolean testAddPatientNonEmpty() {
 PatientRecord.resetCounter();

 // Initialize PriorityCareAdmissions object
 PriorityCareAdmissions careAdmissions = new PriorityCareAdmissions(10);
 // Creating PatientRecord objects
 PatientRecord patient1 = new PatientRecord('X', 24, TriageLevel.RED);
 PatientRecord patient2 = new PatientRecord('F', 83, TriageLevel.GREEN);
 PatientRecord patient3 = new PatientRecord('F', 62, TriageLevel.YELLOW);
 PatientRecord patient4 = new PatientRecord('F', 95, TriageLevel.GREEN);
 PatientRecord patient5 = new PatientRecord('X', 12, TriageLevel.YELLOW);

 // Adding patients to the non-empty queue
 careAdmissions.addPatient(patient1);
 careAdmissions.addPatient(patient2);
 careAdmissions.addPatient(patient3);
 careAdmissions.addPatient(patient4);
 careAdmissions.addPatient(patient5);

 // Expected array after adding patients
 PatientRecord[] expectedArray = {patient1, patient5, patient3, patient4, patient2, null, null, null, null, null};
 PatientRecord[] actualArray = careAdmissions.arrayHeapCopy();

 // Check if expected array and actual array match
 if (!(Arrays.deepEquals(expectedArray, actualArray))) {
 return false;
 }

 // Check if expected size and actual size match
 if (!(5 == careAdmissions.size())) {
 return false;
 }

 return true;
 }


 /**
 * Tests the functionality of addPatient() method by calling addPatient() on a full queue and
 * ensuring the method throws an IllegalStateException.
 *
 * @return true if PriorityCareAdmissions.addPatient() exhibits expected behavior, false
 * otherwise.
 */
 public static boolean testAddPatientFull() {
 try {
 PatientRecord.resetCounter();

 PriorityCareAdmissions careAdmissions = new PriorityCareAdmissions(4);
 // Creating PatientRecord objects
 PatientRecord patient1 = new PatientRecord('X', 24, TriageLevel.RED);
 PatientRecord patient2 = new PatientRecord('F', 83, TriageLevel.GREEN);
 PatientRecord patient3 = new PatientRecord('F', 62, TriageLevel.YELLOW);
 PatientRecord patient4 = new PatientRecord('F', 95, TriageLevel.GREEN);
 PatientRecord patient5 = new PatientRecord('X', 12, TriageLevel.YELLOW);
 // Adding the patients
 careAdmissions.addPatient(patient1);
 careAdmissions.addPatient(patient2);
 careAdmissions.addPatient(patient3);
 careAdmissions.addPatient(patient4);
 // Attempt to add to a full queue
 careAdmissions.addPatient(patient5);
 return false;
 } catch (IllegalStateException e) {
 // Expected exception when adding to a full queue
 } catch (Exception e) {
 return false;
 }
 return true;
 }

 /**
 * Tests the functionality of addPatient() method by calling addPatient() with a null
 * PatientRecord and ensuring the method throws a NullPointerException.
 *
 * @return true if PriorityCareAdmissions.addPatient() exhibits expected behavior, false
 * otherwise.
 */
 public static boolean testAddPatientNull() {
 // TODO complete the implementation of this tester method
 try {
 PatientRecord.resetCounter();

 PriorityCareAdmissions patientQ = new PriorityCareAdmissions(4);

 // Creates PatientRecord objects
 PatientRecord patient1 = new PatientRecord('M', 12, TriageLevel.RED);
 PatientRecord patient2 = new PatientRecord('X', 63, TriageLevel.GREEN);
 PatientRecord patient3 = new PatientRecord('F', 34, TriageLevel.YELLOW);
 PatientRecord patient4 = new PatientRecord('X', 54, TriageLevel.GREEN);
 PatientRecord patient5 = null;
 ;

 // Adds the patients
 patientQ.addPatient(patient1);
 patientQ.addPatient(patient2);
 patientQ.addPatient(patient3);
 patientQ.addPatient(patient4);

 // Adds the null variable
 patientQ.addPatient(patient5);
 return false;
 } catch (NullPointerException e) {

 } catch (Exception e) {
 return false;
 }
 return true;
 }


 /**
 * Tests the functionality of removeBestRecord() method by calling removeBestRecord() on an empty
 * queue.
 *
 * @return true if PriorityCareAdmissions.removeBestRecord() throws a NoSuchElementException,
 * false otherwise
 */
 public static boolean testRemoveBestRecordEmpty() {
 // TODO complete the implementation of this tester method
 try {
 PatientRecord.resetCounter();

 PriorityCareAdmissions pq = new PriorityCareAdmissions(11);

 //Calls delete on a empty queue
 PatientRecord p1 = pq.removeBestRecord();
 return false;
 } catch (NoSuchElementException e) {
 } catch (Exception e) {
 return false;
 }
 return true;
 }


 /**
 * Tests the functionality of removeBestRecord() method by calling removeBestRecord() on a queue
 * of size one.
 *
 * @return true if PriorityCareAdmissions.removeBestRecord() returns the correct PatientRecord and
 * size is 0
 */
 public static boolean testRemoveBestRecordSizeOne() {

 PatientRecord.resetCounter();

 PriorityCareAdmissions patientQ = new PriorityCareAdmissions(13);
 // Creates PatientRecord objects
 PatientRecord patient1 = new PatientRecord('F', 24, TriageLevel.RED);

 // Adds the patients into the queue
 patientQ.addPatient(patient1);

 PatientRecord patient2 = patientQ.removeBestRecord();

 PatientRecord patient6[] = {null, null, null, null, null, null, null, null, null, null, null, null, null};
 PatientRecord patient7[] = patientQ.arrayHeapCopy();

 if (!(Arrays.deepEquals(patient6, patient7))) {
 return false;
 }

 if (!(0 == patientQ.size())) {
 return false;
 }

 if (!(patient2.compareTo(patient1) == 0)) {
 return false;
 }

 return true; // default return statement added to resolve compiler errors
 }

 /**
 * Tests the functionality of removeBestRecord() methods.
 * <p>
 * The removeBestRecord() method must remove, and return the patient record with the highest
 * priority in the queue. The size must be decremented by one, each time the removeBestRecord()
 * method is successfully called.
 * <p>
 * Remove the best record from a queue whose size is at least 6. Consider cases where
 * percolate-down recurses on left and right.
 *
 * @return true if PriorityCareAdmissions.removeBestRecord() returns the correct PatientRecord
 * each time it is called and size is appropriately decremented, false otherwise
 */
 public static boolean testRemoveBestRecordNonEmpty() {

 PatientRecord.resetCounter();

 PriorityCareAdmissions patientQ = new PriorityCareAdmissions(10);

 // Creates PatientRecord objects
 PatientRecord patient1 = new PatientRecord('M', 24, TriageLevel.RED);
 PatientRecord patient2 = new PatientRecord('X', 74, TriageLevel.GREEN);
 PatientRecord patient3 = new PatientRecord('M', 26, TriageLevel.YELLOW);
 PatientRecord patient4 = new PatientRecord('F', 64, TriageLevel.GREEN);
 PatientRecord patient5 = new PatientRecord('M', 45, TriageLevel.YELLOW);
 PatientRecord patient6 = new PatientRecord('M', 3, TriageLevel.GREEN);

 // Adds the patients to the queue
 patientQ.addPatient(patient1);
 patientQ.addPatient(patient2);
 patientQ.addPatient(patient3);
 patientQ.addPatient(patient4);
 patientQ.addPatient(patient5);
 patientQ.addPatient(patient6);

 PatientRecord patient8 = patientQ.removeBestRecord();
 PatientRecord patient9[] = {patient3, patient5, patient6, patient4, patient2, null, null, null, null, null};
 PatientRecord patient7[] = patientQ.arrayHeapCopy();

 if (!(Arrays.deepEquals(patient9, patient7))) {
 return false;
 }

 if (!(patientQ.size() == 5)) {
 return false;
 }

 if (!(patient8.compareTo(patient1) == 0)) {
 return false;
 }
 return true; // default return statement added to resolve compiler errors
 }

 /**
 * Tests the functionality of the clear() method. Should implement at least the following
 * scenarios: - clear can be called on an empty queue with no errors - clear can be called on a
 * non-empty queue with no errors - After calling clear(), the queue should contain zero
 * PatientRecords. - After calling clear(), the size should be 0
 *
 * @return true if PriorityCareAdmissions.clear() functions properly
 */
 public static boolean testClear() {
 try {
 PatientRecord.resetCounter();

 PriorityCareAdmissions patientQ = new PriorityCareAdmissions(10);
 //calling on an empty queue
 patientQ.clear();


 PatientRecord patient1 = new PatientRecord('M', 13, TriageLevel.GREEN);
 PatientRecord patient2 = new PatientRecord('F', 55, TriageLevel.YELLOW);
 PatientRecord patient3 = new PatientRecord('X', 34, TriageLevel.YELLOW);
 PatientRecord patient4 = new PatientRecord('F', 67, TriageLevel.GREEN);
 PatientRecord patient5 = new PatientRecord('X', 87, TriageLevel.RED);

 // adds the patients into the queue
 patientQ.addPatient(patient1);
 patientQ.addPatient(patient2);
 patientQ.addPatient(patient3);
 patientQ.addPatient(patient4);
 patientQ.addPatient(patient5);

 // clears the queue
 patientQ.clear();

 PatientRecord patient6[] = {null, null, null, null, null, null, null, null, null, null};
 PatientRecord patient7[] = patientQ.arrayHeapCopy();

 if (!(Arrays.deepEquals(patient6, patient7))) {
 return false;
 }


 if (patientQ.size() != 0) {
 return false;
 }

 } catch (Exception e) {
 return false;
 }

 return true; // default return statement added to resolve compiler errors
 }


 /**
 * Tests toString() method of PriorityCareAdmissions class.
 *
 * @return true if the tester verifies a correct functionality and false if at least one bug is
 * detected
 */
 public static boolean testToString() {
 // TODO complete the implementation of this tester method
 // Creating PatientRecord objects
 PatientRecord.resetCounter();

 PriorityCareAdmissions patientQ = new PriorityCareAdmissions(10);
 PatientRecord patient1 = new PatientRecord('M', 24, TriageLevel.RED);
 PatientRecord patient2 = new PatientRecord('M', 67, TriageLevel.GREEN);
 PatientRecord patient3 = new PatientRecord('X', 35, TriageLevel.YELLOW);
 PatientRecord patient4 = new PatientRecord('F', 74, TriageLevel.GREEN);
 PatientRecord patient5 = new PatientRecord('M', 37, TriageLevel.YELLOW);

 // Adding the patients
 patientQ.addPatient(patient1);
 patientQ.addPatient(patient2);
 patientQ.addPatient(patient3);
 patientQ.addPatient(patient4);
 patientQ.addPatient(patient5);

 String expected = "22402: 24M (RED) - not seen\n" + "33504: 35X (YELLOW) - not seen\n"
 + "23706: 37M (YELLOW) - not seen\n" + "26703: 67M (GREEN) - not seen\n"
 + "17405: 74F (GREEN) - not seen";

 if (!(expected.equals(patientQ.toString()))) {
 return false;
 }
 return true;
 }


 /**
 * Runs all the tester methods defined in this class.
 *
 * @return true if no bugs are detected.
 */
 public static boolean runAllTests() {

 return testPatientRecordCompareToDifferentTriage()
 && testPatientRecordCompareToSameTriageDifferentArrival()
 && testPatientRecordCompareToSameTriageSameArrival() && testPeekEmpty()
 && testPeekNonEmpty() && testAddPatientEmpty() && testAddPatientNonEmpty()
 && testAddPatientFull() && testAddPatientNull() && testRemoveBestRecordNonEmpty()
 && testRemoveBestRecordEmpty() && testRemoveBestRecordSizeOne() && testClear()
 && testToString();
 }

 /**
 * Main method to run this tester class.
 *
 * @param args list of input arguments if any
 */
 public static void main(String[] args) {
 System.out.println("runAllTests: " + (runAllTests() ? "Pass" : "Failed!"));
 System.out.println("testPatientRecordCompareToDifferentTriage: "
 + (testPatientRecordCompareToDifferentTriage() ? "Pass" : "Failed!"));
 System.out.println("testPatientRecordCompareToSameTriageDifferentArrival: "
 + (testPatientRecordCompareToSameTriageDifferentArrival() ? "Pass" : "Failed!"));
 System.out.println("testPatientRecordCompareToSameTriageSameArrival: "
 + (testPatientRecordCompareToSameTriageSameArrival() ? "Pass" : "Failed!"));
 System.out.println("testConstructor: " + (testConstructor() ? "Pass" : "Failed!"));
 System.out.println("testPeekEmpty: " + (testPeekEmpty() ? "Pass" : "Failed!"));
 System.out.println("testPeekNonEmpty: " + (testPeekNonEmpty() ? "Pass" : "Failed!"));
 System.out.println("testAddPatientEmpty: " + (testAddPatientEmpty() ? "Pass" : "Failed!"));
 System.out
 .println("testAddPatientNonEmpty: " + (testAddPatientNonEmpty() ? "Pass" : "Failed!"));
 System.out.println("testAddPatientFull: " + (testAddPatientFull() ? "Pass" : "Failed!"));
 System.out.println("testAddPatientNull: " + (testAddPatientNull() ? "Pass" : "Failed!"));
 System.out.println(
 "testRemoveBestRecordNonEmpty: " + (testRemoveBestRecordNonEmpty() ? "Pass" : "Failed!"));
 System.out.println(
 "testRemoveBestRecordEmpty: " + (testRemoveBestRecordEmpty() ? "Pass" : "Failed!"));
 System.out.println(
 "testRemoveBestRecordSizeOne: " + (testRemoveBestRecordSizeOne() ? "Pass" : "Failed!"));
 System.out.println("testClear: " + (testClear() ? "Pass" : "Failed!"));
 System.out.println("testToString: " + (testToString() ? "Pass" : "Failed!"));
 }

}