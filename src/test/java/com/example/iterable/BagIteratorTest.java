package com.example.iterable;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.ArrayList;
import java.util.List;

/**
 * Tests for iterator functionality of the Bag class.
 * Covers all aspects of the Iterable interface implementation.
 */
public class BagIteratorTest {
    private Bag<String> bag;

    @BeforeEach
    public void setUp() {
        bag = new Bag<>();
    }

    // ===== Basic Iterator Tests =====
    @Test
    public void testIteratorOnEmptyBag() {
        Iterator<String> it = bag.iterator();
        assertNotNull(it);
        assertFalse(it.hasNext());
    }

    @Test
    public void testIteratorHasNextOnSingleItem() {
        bag.add("item1");
        Iterator<String> it = bag.iterator();
        assertTrue(it.hasNext());
    }

    @Test
    public void testIteratorNextOnSingleItem() {
        bag.add("item1");
        Iterator<String> it = bag.iterator();
        assertEquals("item1", it.next());
    }

    @Test
    public void testIteratorHasNextReturnsFalseAfterExhaustion() {
        bag.add("item1");
        Iterator<String> it = bag.iterator();
        it.next();
        assertFalse(it.hasNext());
    }

    // ===== Iterating Multiple Items =====
    @Test
    public void testIteratorIteratesAllItems() {
        bag.add("item1");
        bag.add("item2");
        bag.add("item3");

        Iterator<String> it = bag.iterator();
        int count = 0;
        while (it.hasNext()) {
            String item = it.next();
            assertNotNull(item);
            assertTrue(item.startsWith("item"));
            count++;
        }
        assertEquals(3, count);
    }

    @Test
    public void testIteratorRetrievesCorrectItems() {
        bag.add("apple");
        bag.add("banana");
        bag.add("cherry");

        List<String> items = new ArrayList<>();
        Iterator<String> it = bag.iterator();
        while (it.hasNext()) {
            items.add(it.next());
        }

        assertEquals(3, items.size());
        assertTrue(items.contains("apple"));
        assertTrue(items.contains("banana"));
        assertTrue(items.contains("cherry"));
    }

    @Test
    public void testIteratorWithDuplicates() {
        bag.add("duplicate");
        bag.add("duplicate");
        bag.add("duplicate");

        Iterator<String> it = bag.iterator();
        int count = 0;
        while (it.hasNext()) {
            assertEquals("duplicate", it.next());
            count++;
        }
        assertEquals(3, count);
    }

    // ===== Iterator with Null Values =====
    @Test
    public void testIteratorWithNull() {
        bag.add("item1");
        bag.add(null);
        bag.add("item2");

        Iterator<String> it = bag.iterator();
        int nullCount = 0;
        int itemCount = 0;
        while (it.hasNext()) {
            String item = it.next();
            if (item == null) {
                nullCount++;
            } else {
                itemCount++;
            }
        }
        assertEquals(1, nullCount);
        assertEquals(2, itemCount);
    }

    @Test
    public void testIteratorWithMultipleNulls() {
        bag.add(null);
        bag.add(null);
        bag.add(null);

        Iterator<String> it = bag.iterator();
        int count = 0;
        while (it.hasNext()) {
            assertNull(it.next());
            count++;
        }
        assertEquals(3, count);
    }

    @Test
    public void testIteratorWithOnlyNull() {
        bag.add(null);

        Iterator<String> it = bag.iterator();
        assertTrue(it.hasNext());
        assertNull(it.next());
        assertFalse(it.hasNext());
    }

    // ===== Exception Tests =====
    @Test
    public void testIteratorThrowsNoSuchElementExceptionWhenEmpty() {
        Iterator<String> it = bag.iterator();
        assertThrows(NoSuchElementException.class, () -> it.next());
    }

    @Test
    public void testIteratorThrowsNoSuchElementExceptionAfterExhaustion() {
        bag.add("item1");
        Iterator<String> it = bag.iterator();
        it.next();
        assertThrows(NoSuchElementException.class, () -> it.next());
    }

    @Test
    public void testIteratorThrowsExceptionOnMultipleNextCalls() {
        bag.add("item1");
        bag.add("item2");
        Iterator<String> it = bag.iterator();
        it.next();
        it.next();
        assertThrows(NoSuchElementException.class, () -> it.next());
        assertThrows(NoSuchElementException.class, () -> it.next());
    }

    // ===== Iterator Remove Tests =====
    @Test
    public void testIteratorRemove() {
        bag.add("item1");
        bag.add("item2");
        bag.add("item3");

        Iterator<String> it = bag.iterator();
        it.next(); // item1
        it.remove();

        assertEquals(2, bag.size());
        assertFalse(bag.contains("item1"));
    }

    @Test
    public void testIteratorRemoveMultipleItems() {
        bag.add("item1");
        bag.add("item2");
        bag.add("item3");
        bag.add("item4");

        Iterator<String> it = bag.iterator();
        it.next(); // item1
        it.remove();
        it.next(); // item2
        it.remove();

        assertEquals(2, bag.size());
    }

    @Test
    public void testIteratorRemoveLastItem() {
        bag.add("item1");
        bag.add("item2");

        Iterator<String> it = bag.iterator();
        it.next();
        it.next();
        it.remove();

        assertEquals(1, bag.size());
        assertTrue(bag.contains("item1"));
    }

    @Test
    public void testIteratorRemoveNull() {
        bag.add("item1");
        bag.add(null);
        bag.add("item2");

        Iterator<String> it = bag.iterator();
        while (it.hasNext()) {
            String item = it.next();
            if (item == null) {
                it.remove();
            }
        }

        assertEquals(2, bag.size());
        assertFalse(bag.contains(null));
    }

    // ===== Multiple Iterator Tests =====
    @Test
    public void testMultipleIterators() {
        bag.add("item1");
        bag.add("item2");

        Iterator<String> it1 = bag.iterator();
        Iterator<String> it2 = bag.iterator();

        assertTrue(it1.hasNext());
        assertTrue(it2.hasNext());
        assertEquals(it1.next(), it2.next());
    }

    @Test
    public void testMultipleIteratorsIndependent() {
        bag.add("item1");
        bag.add("item2");
        bag.add("item3");

        Iterator<String> it1 = bag.iterator();
        Iterator<String> it2 = bag.iterator();

        it1.next();
        it1.next();

        assertTrue(it1.hasNext());
        assertTrue(it2.hasNext());

        assertEquals("item1", it2.next());
    }

    @Test
    public void testIteratorAfterModification() {
        bag.add("item1");
        bag.add("item2");

        Iterator<String> it = bag.iterator();
        it.next();

        // Modify bag
        bag.add("item3");

        // Original iterator should continue to work
        assertTrue(it.hasNext());
    }

    // ===== Enhanced For-Each Loop Tests =====
    @Test
    public void testForEachLoop() {
        bag.add("item1");
        bag.add("item2");
        bag.add("item3");

        int count = 0;
        for (String item : bag) {
            assertNotNull(item);
            count++;
        }
        assertEquals(3, count);
    }

    @Test
    public void testForEachLoopWithDuplicates() {
        bag.add("same");
        bag.add("same");
        bag.add("same");

        int count = 0;
        for (String item : bag) {
            assertEquals("same", item);
            count++;
        }
        assertEquals(3, count);
    }

    @Test
    public void testForEachLoopWithNull() {
        bag.add("item1");
        bag.add(null);
        bag.add("item2");

        int nullCount = 0;
        for (String item : bag) {
            if (item == null) {
                nullCount++;
            }
        }
        assertEquals(1, nullCount);
    }

    @Test
    public void testForEachLoopOnEmptyBag() {
        int count = 0;
        for (String item : bag) {
            count++;
        }
        assertEquals(0, count);
    }

    @Test
    public void testNestedForEachLoops() {
        Bag<Integer> bag1 = new Bag<>();
        Bag<Integer> bag2 = new Bag<>();

        bag1.add(1);
        bag1.add(2);
        bag2.add(10);
        bag2.add(20);

        int sum = 0;
        for (Integer i : bag1) {
            for (Integer j : bag2) {
                sum += i * j;
            }
        }

        // (1*10 + 1*20) + (2*10 + 2*20) = 30 + 60 = 90
        assertEquals(90, sum);
    }

    // ===== Large Dataset Iterator Tests =====
    @Test
    public void testIteratorWithLargeDataset() {
        for (int i = 0; i < 10000; i++) {
            bag.add("item" + i);
        }

        Iterator<String> it = bag.iterator();
        int count = 0;
        while (it.hasNext()) {
            assertNotNull(it.next());
            count++;
        }
        assertEquals(10000, count);
    }

    @Test
    public void testForEachWithLargeDataset() {
        for (int i = 0; i < 5000; i++) {
            bag.add("item" + i);
        }

        int count = 0;
        for (String item : bag) {
            assertNotNull(item);
            count++;
        }
        assertEquals(5000, count);
    }

    @Test
    public void testIteratorRemoveFromLargeDataset() {
        for (int i = 0; i < 1000; i++) {
            bag.add("item" + i);
        }

        Iterator<String> it = bag.iterator();
        int removeCount = 0;
        while (it.hasNext()) {
            String item = it.next();
            if (item.endsWith("0") || item.endsWith("5")) {
                it.remove();
                removeCount++;
            }
        }

        assertTrue(removeCount > 0);
        assertEquals(1000 - removeCount, bag.size());
    }

    // ===== Iterator State Tests =====
    @Test
    public void testHasNextDoesNotAdvanceIterator() {
        bag.add("item1");
        bag.add("item2");

        Iterator<String> it = bag.iterator();
        assertTrue(it.hasNext());
        assertTrue(it.hasNext());
        assertTrue(it.hasNext());

        assertEquals("item1", it.next());
    }

    @Test
    public void testIteratorExhaustion() {
        bag.add("item1");
        bag.add("item2");

        Iterator<String> it = bag.iterator();
        it.next();
        it.next();

        assertFalse(it.hasNext());
        assertFalse(it.hasNext());
    }

    @Test
    public void testEmptyIteratorHasNext() {
        Iterator<String> it = bag.iterator();
        assertFalse(it.hasNext());
        assertFalse(it.hasNext());
    }

    // ===== Type Parameterization Tests =====
    @Test
    public void testIteratorWithIntegers() {
        Bag<Integer> intBag = new Bag<>();
        intBag.add(1);
        intBag.add(2);
        intBag.add(3);

        int sum = 0;
        for (Integer i : intBag) {
            sum += i;
        }
        assertEquals(6, sum);
    }

    @Test
    public void testIteratorWithCustomObjects() {
        Bag<Object> objBag = new Bag<>();
        Object obj1 = new Object();
        Object obj2 = new Object();
        objBag.add(obj1);
        objBag.add(obj2);

        int count = 0;
        for (Object obj : objBag) {
            assertNotNull(obj);
            count++;
        }
        assertEquals(2, count);
    }
}