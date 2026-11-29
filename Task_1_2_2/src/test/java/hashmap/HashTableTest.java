package hashmap;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Tests for the custom HashTable implementation.
 */
public class HashTableTest {
    private HashTable<String, Number> hashTable;

    @BeforeEach
    public void setUp() {
        this.hashTable = new HashTable<>();
    }

    @Test
    public void testPutAndGet() {
        Assertions.assertTrue(this.hashTable.isEmpty());
        this.hashTable.put("one", 1);
        this.hashTable.put("two", 2.0);
        Assertions.assertEquals(2, this.hashTable.size());
        Assertions.assertEquals(1, this.hashTable.get("one"));
        Assertions.assertEquals(2.0, this.hashTable.get("two"));
        Assertions.assertNull(this.hashTable.get("nonexistent"));
    }

    @Test
    public void testUpdate() {
        this.hashTable.put("one", 1);
        this.hashTable.update("one", 1.0);
        Assertions.assertEquals(1.0, this.hashTable.get("one"));
        Assertions.assertThrows(NoSuchElementException.class,
                () -> this.hashTable.update("missing", 42));
    }

    @Test
    public void testContainsKey() {
        this.hashTable.put("test", 100);
        Assertions.assertTrue(this.hashTable.containsKey("test"));
        Assertions.assertFalse(this.hashTable.containsKey("other"));
    }

    @Test
    public void testRemove() {
        this.hashTable.put("a", 10);
        this.hashTable.put("b", 20);
        Assertions.assertEquals(2, this.hashTable.size());
        Integer removed = (Integer) this.hashTable.remove("a");
        Assertions.assertEquals(10, removed);
        Assertions.assertEquals(1, this.hashTable.size());
        Assertions.assertFalse(this.hashTable.containsKey("a"));
        Assertions.assertNull(this.hashTable.remove("nonexistent"));
    }

    @Test
    public void testNullKey() {
        this.hashTable.put(null, 999);
        Assertions.assertTrue(this.hashTable.containsKey(null));
        Assertions.assertEquals(999, this.hashTable.get(null));
        this.hashTable.remove(null);
        Assertions.assertFalse(this.hashTable.containsKey(null));
        Assertions.assertNull(this.hashTable.get(null));
    }

    @Test
    public void testResizeAndCollisions() {
        for (int i = 0; i < 100; ++i) {
            this.hashTable.put("key" + i, i);
        }

        Assertions.assertEquals(100, this.hashTable.size());

        for (int i = 0; i < 100; ++i) {
            Assertions.assertEquals(i, this.hashTable.get("key" + i));
        }
    }

    @Test
    public void testIterator() {
        this.hashTable.put("A", 1);
        this.hashTable.put("B", 2);
        int count = 0;

        for (MapEntry<String, Number> entry : this.hashTable) {
            Assertions.assertNotNull(entry.getKey());
            Assertions.assertNotNull(entry.getValue());
            ++count;
        }

        Assertions.assertEquals(2, count);
    }

    @Test
    public void testConcurrentModificationException() {
        this.hashTable.put("A", 1);
        this.hashTable.put("B", 2);
        Iterator<MapEntry<String, Number>> iterator = this.hashTable.iterator();
        Assertions.assertTrue(iterator.hasNext());
        this.hashTable.put("C", 3);
        Assertions.assertThrows(ConcurrentModificationException.class, iterator::next);
    }

    @Test
    public void testEqualsAndHashCode() {
        HashTable<String, Number> t1 = new HashTable<>();
        HashTable<String, Number> t2 = new HashTable<>();
        t1.put("x", 10);
        t2.put("x", 10);
        Assertions.assertEquals(t1, t2);
        Assertions.assertEquals(t1.hashCode(), t2.hashCode());
        t2.put("y", 20);
        Assertions.assertNotEquals(t1, t2);
    }

    @Test
    public void testToString() {
        this.hashTable.put("key", 123);
        String str = this.hashTable.toString();
        Assertions.assertTrue(str.contains("key=123"));
    }
}