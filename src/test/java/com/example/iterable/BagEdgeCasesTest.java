package com.example.iterable;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for edge cases of the Bag class.
 * Covers boundary conditions, null handling, empty states, and stress scenarios.
 */
public class BagEdgeCasesTest {
    private Bag<String> bag;

    @BeforeEach
    public void setUp() {
        bag = new Bag<>();
    }

    // ===== Null Handling =====
    @Test
    public void testAddNullItem() {
        bag.add(null);
        assertEquals(1, bag.size());
        assertTrue(bag.contains(null));
    }

    @Test
    public void testAddMultipleNulls() {
        bag.add(null);
        bag.add(null);
        bag.add(null);
        assertEquals(3, bag.size());
        assertTrue(bag.contains(null));
    }

    @Test
    public void testRemoveNull() {
        bag.add(null);
        bag.add("item1");
        assertTrue(bag.remove(null));
        assertEquals(1, bag.size());
        assertFalse(bag.contains(null));
    }

    @Test
    public void testRemoveNullFromEmptyBag() {
        assertFalse(bag.remove(null));
        assertEquals(0, bag.size());
    }

    @Test
    public void testContainsNullWhenEmpty() {
        assertFalse(bag.contains(null));
    }

    @Test
    public void testContainsNullWhenPresent() {
        bag.add(null);
        assertTrue(bag.contains(null));
    }

    @Test
    public void testMixedNullAndNonNull() {
        bag.add("item1");
        bag.add(null);
        bag.add("item2");
        bag.add(null);

        assertEquals(4, bag.size());
        assertTrue(bag.contains(null));
        assertTrue(bag.contains("item1"));
        assertTrue(bag.contains("item2"));
    }

    // ===== Empty Bag Operations =====
    @Test
    public void testRemoveFromEmptyBag() {
        assertFalse(bag.remove("item1"));
        assertEquals(0, bag.size());
        assertTrue(bag.isEmpty());
    }

    @Test
    public void testContainsInEmptyBag() {
        assertFalse(bag.contains("item1"));
    }

    @Test
    public void testSizeOfEmptyBag() {
        assertEquals(0, bag.size());
    }

    @Test
    public void testIsEmptyOnNewBag() {
        assertTrue(bag.isEmpty());
    }

    @Test
    public void testMultipleRemovesFromEmptyBag() {
        assertFalse(bag.remove("item1"));
        assertFalse(bag.remove("item2"));
        assertFalse(bag.remove("item3"));
        assertEquals(0, bag.size());
    }

    // ===== Boundary Conditions =====
    @Test
    public void testRemoveUntilEmpty() {
        bag.add("item1");
        bag.add("item2");
        bag.remove("item1");
        bag.remove("item2");
        assertTrue(bag.isEmpty());
        assertEquals(0, bag.size());
    }

    @Test
    public void testRemoveLastItem() {
        bag.add("only");
        assertTrue(bag.remove("only"));
        assertTrue(bag.isEmpty());
        assertEquals(0, bag.size());
    }

    @Test
    public void testAddAfterEmptying() {
        bag.add("item1");
        bag.remove("item1");
        bag.add("item2");
        assertEquals(1, bag.size());
        assertTrue(bag.contains("item2"));
    }

    @Test
    public void testRemoveSameItemMultipleTimes() {
        bag.add("item");
        assertTrue(bag.remove("item"));
        assertFalse(bag.remove("item"));
        assertFalse(bag.remove("item"));
        assertEquals(0, bag.size());
    }

    // ===== Duplicate Handling =====
    @Test
    public void testManyDuplicates() {
        for (int i = 0; i < 100; i++) {
            bag.add("duplicate");
        }
        assertEquals(100, bag.size());

        bag.remove("duplicate");
        assertEquals(99, bag.size());
        assertTrue(bag.contains("duplicate"));
    }

    @Test
    public void testRemoveAllDuplicates() {
        bag.add("dup");
        bag.add("dup");
        bag.add("dup");

        assertTrue(bag.remove("dup"));
        assertTrue(bag.remove("dup"));
        assertTrue(bag.remove("dup"));
        assertFalse(bag.remove("dup"));

        assertEquals(0, bag.size());
        assertFalse(bag.contains("dup"));
    }

    // ===== Stress Tests =====
    @Test
    public void testLargeNumberOfItems() {
        for (int i = 0; i < 10000; i++) {
            bag.add("item" + i);
        }
        assertEquals(10000, bag.size());
        assertTrue(bag.contains("item5000"));
        assertFalse(bag.contains("item10000"));
    }

    @Test
    public void testLargeNumberOfDuplicates() {
        for (int i = 0; i < 5000; i++) {
            bag.add("same");
        }
        assertEquals(5000, bag.size());
        assertTrue(bag.contains("same"));
    }

    @Test
    public void testManyAddsAndRemoves() {
        for (int i = 0; i < 1000; i++) {
            bag.add("item" + i);
        }

        for (int i = 0; i < 500; i++) {
            bag.remove("item" + i);
        }

        assertEquals(500, bag.size());
        assertFalse(bag.contains("item0"));
        assertTrue(bag.contains("item999"));
    }

    @Test
    public void testAlternatingOperations() {
        for (int i = 0; i < 1000; i++) {
            bag.add("item" + i);
            if (i % 2 == 0) {
                bag.remove("item" + i);
            }
        }
        assertEquals(500, bag.size());
    }

    // ===== Special String Cases =====
    @Test
    public void testEmptyString() {
        bag.add("");
        assertEquals(1, bag.size());
        assertTrue(bag.contains(""));
        assertTrue(bag.remove(""));
        assertEquals(0, bag.size());
    }

    @Test
    public void testWhitespaceStrings() {
        bag.add(" ");
        bag.add("  ");
        bag.add("\t");
        bag.add("\n");

        assertEquals(4, bag.size());
        assertTrue(bag.contains(" "));
        assertTrue(bag.contains("\t"));
    }

    @Test
    public void testVeryLongString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 10000; i++) {
            sb.append("a");
        }
        String longString = sb.toString();

        bag.add(longString);
        assertTrue(bag.contains(longString));
        assertEquals(1, bag.size());
    }

    @Test
    public void testSpecialCharacters() {
        bag.add("!@#$%^&*()");
        bag.add("你好");
        bag.add("😀😁😂");
        bag.add("\\n\\t\\r");

        assertEquals(4, bag.size());
        assertTrue(bag.contains("!@#$%^&*()"));
        assertTrue(bag.contains("你好"));
        assertTrue(bag.contains("😀😁😂"));
    }

    // ===== Type Edge Cases =====
    @Test
    public void testBagWithCustomObjects() {
        Bag<Object> objBag = new Bag<>();
        Object obj1 = new Object();
        Object obj2 = new Object();

        objBag.add(obj1);
        objBag.add(obj2);

        assertEquals(2, objBag.size());
        assertTrue(objBag.contains(obj1));
        assertTrue(objBag.contains(obj2));
        assertFalse(objBag.contains(new Object()));
    }

    @Test
    public void testBagWithMixedNullAndObjects() {
        Bag<Object> objBag = new Bag<>();
        Object obj = new Object();

        objBag.add(obj);
        objBag.add(null);
        objBag.add(obj);
        objBag.add(null);

        assertEquals(4, objBag.size());
        assertTrue(objBag.contains(obj));
        assertTrue(objBag.contains(null));
    }

    // ===== State Transition Edge Cases =====
    @Test
    public void testEmptyToNonEmptyToEmpty() {
        assertTrue(bag.isEmpty());

        bag.add("item");
        assertFalse(bag.isEmpty());

        bag.remove("item");
        assertTrue(bag.isEmpty());
    }

    @Test
    public void testRepeatedEmptyingAndFilling() {
        for (int i = 0; i < 10; i++) {
            bag.add("item");
            assertEquals(1, bag.size());
            bag.remove("item");
            assertEquals(0, bag.size());
            assertTrue(bag.isEmpty());
        }
    }

    @Test
    public void testContainsAfterMultipleRemovals() {
        bag.add("item");
        bag.add("item");
        bag.add("item");

        bag.remove("item");
        assertTrue(bag.contains("item"));

        bag.remove("item");
        assertTrue(bag.contains("item"));

        bag.remove("item");
        assertFalse(bag.contains("item"));
    }
}