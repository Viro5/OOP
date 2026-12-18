package hashmap;

import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Юнит-тесты для проверки класса HashTable.
 */
public class HashTableTest {

    private HashTable<String, Number> hashTable;

    @BeforeEach
    public void setUp() {
        hashTable = new HashTable<>();
    }

    @Test
    public void testPutAndGet() {
        Assertions.assertTrue(hashTable.isEmpty());
        hashTable.put("one", 1);
        hashTable.put("two", 2.0);

        Assertions.assertEquals(2, hashTable.size());
        Assertions.assertEquals(1, hashTable.get("one"));
        Assertions.assertEquals(2.0, hashTable.get("two"));
        Assertions.assertNull(hashTable.get("nonexistent"));
    }

    @Test
    public void testUpdate() {
        hashTable.put("one", 1);
        hashTable.update("one", 1.0);
        Assertions.assertEquals(1.0, hashTable.get("one"));

        Assertions.assertThrows(NoSuchElementException.class, () -> {
            hashTable.update("missing", 42);
        });
    }

    @Test
    public void testContainsKeyAndValue() {
        hashTable.put("test", 100);
        hashTable.put("another", 200);

        Assertions.assertTrue(hashTable.containsKey("test"));
        Assertions.assertFalse(hashTable.containsKey("other"));

        Assertions.assertTrue(hashTable.containsValue(100));
        Assertions.assertFalse(hashTable.containsValue(999));
    }

    @Test
    public void testRemove() {
        hashTable.put("a", 10);
        hashTable.put("b", 20);
        Assertions.assertEquals(2, hashTable.size());

        Integer removed = (Integer) hashTable.remove("a");
        Assertions.assertEquals(10, removed);
        Assertions.assertEquals(1, hashTable.size());
        Assertions.assertFalse(hashTable.containsKey("a"));
        Assertions.assertNull(hashTable.remove("nonexistent"));
    }

    @Test
    public void testNullKey() {
        hashTable.put(null, 999);
        Assertions.assertTrue(hashTable.containsKey(null));
        Assertions.assertEquals(999, hashTable.get(null));

        hashTable.remove(null);
        Assertions.assertFalse(hashTable.containsKey(null));
        Assertions.assertNull(hashTable.get(null));
    }

    @Test
    public void testResizeAndCollisions() {
        for (int i = 0; i < 100; i++) {
            hashTable.put("key" + i, i);
        }

        Assertions.assertEquals(100, hashTable.size());
        for (int i = 0; i < 100; i++) {
            Assertions.assertEquals(i, hashTable.get("key" + i));
        }
    }

    @Test
    public void testIterator() {
        hashTable.put("A", 1);
        hashTable.put("B", 2);

        int count = 0;
        for (MapEntry<String, Number> entry : hashTable) {
            Assertions.assertNotNull(entry.getKey());
            Assertions.assertNotNull(entry.getValue());
            count++;
        }
        Assertions.assertEquals(2, count);
    }

    @Test
    public void testIteratorRemove() {
        hashTable.put("A", 1);
        hashTable.put("B", 2);

        Iterator<MapEntry<String, Number>> iterator = hashTable.iterator();
        while (iterator.hasNext()) {
            MapEntry<String, Number> entry = iterator.next();
            if (entry.getKey().equals("A")) {
                iterator.remove();
            }
        }
        Assertions.assertEquals(1, hashTable.size());
        Assertions.assertFalse(hashTable.containsKey("A"));
        Assertions.assertTrue(hashTable.containsKey("B"));
    }

    @Test
    public void testConcurrentModificationException() {
        hashTable.put("A", 1);
        hashTable.put("B", 2);

        Iterator<MapEntry<String, Number>> iterator = hashTable.iterator();
        Assertions.assertTrue(iterator.hasNext());

        hashTable.put("C", 3);

        Assertions.assertThrows(ConcurrentModificationException.class, () -> {
            iterator.next();
        });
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

        Assertions.assertEquals(t1, t1);
        Assertions.assertNotEquals(t1, null);
        Assertions.assertNotEquals(t1, new Object());
        Assertions.assertNotEquals(t1, new HashMap<>());
    }

    @Test
    public void testToString() {
        hashTable.put("key", 123);
        String str = hashTable.toString();
        Assertions.assertTrue(str.contains("key=123"));
    }

    @Test
    public void testClearAndPutAll() {
        hashTable.put("A", 1);
        hashTable.put("B", 2);
        hashTable.clear();

        Assertions.assertTrue(hashTable.isEmpty());
        Assertions.assertEquals(0, hashTable.size());

        Map<String, Number> map = new HashMap<>();
        map.put("C", 3);
        map.put("D", 4);
        hashTable.putAll(map);

        Assertions.assertEquals(2, hashTable.size());
        Assertions.assertEquals(3, hashTable.get("C"));
        Assertions.assertEquals(4, hashTable.get("D"));
    }

    @Test
    public void testConstructorsAndExceptions() {
        Assertions.assertThrows(IllegalArgumentException.class,
                () -> new HashTable<>(-1, 0.75f));
        Assertions.assertThrows(IllegalArgumentException.class,
                () -> new HashTable<>(16, -1.0f));
        Assertions.assertThrows(IllegalArgumentException.class,
                () -> new HashTable<>(16, Float.NaN));

        HashTable<String, Number> customTable = new HashTable<>(32, 0.5f);
        Assertions.assertTrue(customTable.isEmpty());
    }

    @Test
    public void testMapEntryMethods() {
        MapEntry<String, Number> entry = new MapEntry<>("key", 1);

        Assertions.assertEquals("key", entry.getKey());
        Assertions.assertEquals(1, entry.getValue());

        Number oldValue = entry.setValue(2);
        Assertions.assertEquals(1, oldValue);
        Assertions.assertEquals(2, entry.getValue());

        MapEntry<String, Number> sameEntry = new MapEntry<>("key", 2);
        MapEntry<String, Number> diffKeyEntry = new MapEntry<>("other", 2);

        Assertions.assertEquals(entry, sameEntry);
        Assertions.assertEquals(entry, entry);
        Assertions.assertNotEquals(entry, diffKeyEntry);

        MapEntry<String, Number> diffValueEntry = new MapEntry<>("key", 3);
        Assertions.assertNotEquals(entry, diffValueEntry);

        Assertions.assertNotEquals(entry, null);
        Assertions.assertNotEquals(entry, new Object());

        Assertions.assertEquals(entry.hashCode(), sameEntry.hashCode());
        Assertions.assertEquals("key=2", entry.toString());
    }

    @Test
    public void testEntrySetAndKeySetAndValues() {
        hashTable.put("A", 1);
        hashTable.put("B", 2);

        Assertions.assertTrue(hashTable.keySet().contains("A"));
        Assertions.assertEquals(2, hashTable.keySet().size());

        Assertions.assertTrue(hashTable.values().contains(1));
        Assertions.assertEquals(2, hashTable.values().size());

        Assertions.assertEquals(2, hashTable.entrySet().size());
        boolean found = false;
        for (Map.Entry<String, Number> entry : hashTable.entrySet()) {
            if (entry.getKey().equals("A") && entry.getValue().equals(1)) {
                found = true;
            }
        }
        Assertions.assertTrue(found);
    }
}