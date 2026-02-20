// --== Fall 2023 File Header Information ==--
// Name: Srijan Gupta
// Email: sgupta285@wisc.edu
// Group: F12
// TA: Binwei Yao
// Lecturer: Gary Dahl
// Notes to Grader:

import java.util.LinkedList;
import java.util.NoSuchElementException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

/**
 * A custom implementation of a hashtable map with user-defined generic key and value types.
 */
@SuppressWarnings("unchecked")
public class HashtableMap<KeyType, ValueType> implements MapADT<KeyType, ValueType> {

 // Member variables
 // Array of linked lists to store the key-value pairs
 protected LinkedList[] table;
 // Counter for the total number of entries in the hashtable
 private int size = 0;
 // Current maximum number of entries the hashtable can hold
 private int capacity;

 /**
 * Default constructor sets up a hashtable with 32 slots.
 */
 public HashtableMap() {
 this.capacity = 32;
 table = new LinkedList[this.capacity];
 table = (LinkedList<pair1>[])table;
 }

 /**
 * User-defined constructor for setting hashtable capacity.
 * @param capacity Desired capacity for the hashtable
 */
 public HashtableMap(int capacity){
 this.capacity = capacity;
 table = new LinkedList[this.capacity];
 table = (LinkedList<pair1>[])table;
 }

 /**
 * Inner class to hold key-value pairings.
 */
 protected class pair1 {
 public KeyType key;
 public ValueType value;

 public pair1(KeyType key, ValueType value) {
 this.key = key;
 this.value = value;
 }
 }

 /**
 * Adds a new key-value pair to the hashtable.
 * @param key Unique identifier for the entry.
 * @param value Data associated with the key.
 * @throws IllegalArgumentException If key is null or duplicate.
 */
 @Override
 public void put(KeyType key, ValueType value) throws IllegalArgumentException {
 if (key == null || this.containsKey(key)){
 throw new IllegalArgumentException("Invalid or duplicate key.");
 }

 pair1 newEntry = new pair1(key, value);
 int bucketIndex = key.hashCode() % this.capacity;

 LinkedList<pair1> Bucket1 = this.table[bucketIndex];
 if (Bucket1 == null){
 Bucket1 = new LinkedList<pair1>();
 Bucket1.add(newEntry);
 this.table[bucketIndex] = Bucket1;
 }
 else{
 Bucket1.add(newEntry);
 }
 size++;

 // Check and adjust capacity if needed
 if (shouldResize()){
 adjustCapacity();
 }
 }

 /**
 * Determines if a specific key is present in the hashtable.
 * @param key Key to search for.
 * @return True if the key is found.
 */
 @Override
 public boolean containsKey(KeyType key) {
 int bucketIndex = key.hashCode() % this.capacity;
 LinkedList<pair1> bucket = this.table[bucketIndex];

 if (bucket == null){
 return false;
 }

 for (pair1 entry : bucket){
 if (entry.key.equals(key)){
 return true;
 }
 }

 return false;
 }

 /**
 * Retrieves the value associated with a given key.
 * @param key Key whose value is needed.
 * @throws NoSuchElementException If key is not found.
 * @return Value linked to the key.
 */
 @Override
 public ValueType get(KeyType key) throws NoSuchElementException {
 if (!this.containsKey(key)){
 throw new NoSuchElementException("Key not found in hashtable.");
 }

 int index1 = key.hashCode() % this.capacity;
 LinkedList<pair1> bucket = this.table[index1];

 for (pair1 entry : bucket){
 if (entry.key.equals(key)){
 return entry.value;
 }
 }

 return null;
 }

 /**
 * Removes a key-value pair from the hashtable.
 * @param key Key of the pair to be removed.
 * @throws NoSuchElementException If the key does not exist.
 * @return Value of the removed key.
 */
 @Override
 public ValueType remove(KeyType key) throws NoSuchElementException {
 if (!this.containsKey(key)) {
 throw new NoSuchElementException("Key not present in hashtable.");
 }

 int bucketIndex = key.hashCode() % this.capacity;
 LinkedList<pair1> bucket = this.table[bucketIndex];

 for (pair1 entry : bucket){
 if (entry.key.equals(key)){
 bucket.remove(entry);
 size--;
 return entry.value;
 }
 }

 return null;
 }

 /**
 * Empties the hashtable, resetting its size.
 */
 @Override
 public void clear() {
 table = new LinkedList[this.capacity];
 table = (LinkedList<pair1>[])table;
 size = 0;
 }

 /**
 * Retrieves the current number of entries in the hashtable.
 * @return Number of entries.
 */
 @Override
 public int getSize() {
 return size;
 }

 /**
 * Fetches the current capacity of the hashtable.
 * @return The total number of slots in the hashtable.
 */
 @Override
 public int getCapacity() {
 return this.capacity;
 }

 /**
 * Checks if the hashtable needs to be resized based on load factor.
 * @return True if the resizing condition is met.
 */
 private boolean shouldResize() {
 double loadFactor = (double) this.size / this.capacity;
 return loadFactor >= 0.75;
 }

 /**
 * Resizes the hashtable and rehashes all entries.
 */
 private void adjustCapacity() {
 this.capacity *= 2;
 LinkedList<pair1>[] oldTable = this.table;
 this.table = new LinkedList[this.capacity];
 this.table = (LinkedList<pair1>[]) this.table;
 this.size = 0;

 for (LinkedList<pair1> bucket : oldTable) {
 if (bucket != null) {
 for (pair1 entry : bucket) {
 this.put(entry.key, entry.value);
 }
 }
 }
 }

 // Test cases

 /**
 * Test for removing entries from the hashtable.
 */
 @Test
 public void testRemove() {
 HashtableMap<String, String> hashtable = new HashtableMap<>();
 hashtable.put("word1", "word 1");
 hashtable.put("word2", "word 2");
 hashtable.put("word3", "word 3");

 String valRemove = hashtable.remove("word2");
 Assertions.assertEquals("word 2", valRemove);
 Assertions.assertFalse(hashtable.containsKey("word2"));
 Assertions.assertEquals(2, hashtable.getSize());
 }

 /**
 * Test for hashtable resizing.
 */
 @Test
 public void testResizing() {
 HashtableMap<String, String> hashtable = new HashtableMap<>(7);
 hashtable.put("word1", "word 1");
 hashtable.put("word2", "word 2");
 hashtable.put("word3", "word 3");
 hashtable.put("word4", "word 4");
 hashtable.put("word5", "word 5");

 Assertions.assertEquals(7, hashtable.getCapacity());
 Assertions.assertEquals(5, hashtable.getSize());
 hashtable.put("word6", "word 6");
 Assertions.assertEquals(14, hashtable.getCapacity());
 Assertions.assertEquals(6, hashtable.getSize());
 }

 /**
 * Test for put and get operations in the hashtable.
 */
 @Test
 public void testPutAndGet() {
 HashtableMap<String, String> hashtable = new HashtableMap<>();
 hashtable.put("word1", "word 1");
 hashtable.put("word2", "word 2");
 hashtable.put("word3", "word 3");
 hashtable.put("word4", "word 4");
 hashtable.put("word5", "word 5");

 Assertions.assertEquals("word 1", hashtable.get("word1"));
 Assertions.assertEquals("word 2", hashtable.get("word2"));
 Assertions.assertEquals("word 3", hashtable.get("word3"));
 Assertions.assertEquals("word 4", hashtable.get("word4"));
 Assertions.assertEquals("word 5", hashtable.get("word5"));
 Assertions.assertEquals(5, hashtable.getSize());
 }

 /**
 * Test for clearing the hashtable.
 */
 @Test
 public void testClear() {
 HashtableMap<String, String> hashtable = new HashtableMap<>();
 hashtable.put("word1", "word 1");
 hashtable.put("word2", "word 2");
 hashtable.put("word3", "word 3");
 hashtable.put("word4", "word 4");
 hashtable.put("word5", "word 5");

 Assertions.assertEquals(5, hashtable.getSize());
 hashtable.clear();
 Assertions.assertFalse(hashtable.containsKey("word1"));
 Assertions.assertFalse(hashtable.containsKey("word2"));
 Assertions.assertFalse(hashtable.containsKey("word3"));
 Assertions.assertFalse(hashtable.containsKey("word4"));
 Assertions.assertFalse(hashtable.containsKey("word5"));
 Assertions.assertEquals(0, hashtable.getSize());
 }

 @Test
 void testContainsKey () {
 HashtableMap<Integer, String> hashtable = new HashtableMap<>();
 hashtable.put(1,"number 1" );
 Assertions.assertTrue(hashtable.containsKey(1));
 }
 }

