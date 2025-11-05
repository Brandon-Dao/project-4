package com.example.iterable;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for normal operations of the Bag class.
 * Covers typical usage scenarios and common workflows.
 */
public class BagNormalOperationsTest {
    private Bag<String> bag;

    @BeforeEach
    public void setUp() {
        bag = new Bag<>();
    }

    // ===== Constructor Tests =====
    @Test
    public void testNewBagIsEmpty() {
        assertTrue(bag.isEmpty());
        assertEquals(0, bag.size());
    }

    // ===== Add Tests =====
    @Test
    public void testAddSingleItem() {
        bag.add("item1");
        assertFalse(bag.isEmpty());
        assertEquals(1, bag.size());
        assertTrue(bag.contains("item1"));
    }

    @Test
    public void testAddMultipleItems() {
        bag.add("item1");
        bag.add("item2");
        bag.add("item3");
        assertEquals(3, bag.size());
        assertTrue(bag.contains("item1"));
        assertTrue(bag.contains("item2"));
        assertTrue(bag.contains("item3"));
    }

    @Test
    public void testAddDuplicateItems() {
        bag.add("duplicate");
        bag.add("duplicate");
        bag.add("duplicate");
        assertEquals(3, bag.size());
        assertTrue(bag.contains("duplicate"));
    }

    // ===== Remove Tests =====
    @Test
    public void testRemoveExistingItem() {
        bag.add("item1");
        bag.add("item2");
        assertTrue(bag.remove("item1"));
        assertEquals(1, bag.size());
        assertFalse(bag.contains("item1"));
        assertTrue(bag.contains("item2"));
    }

    @Test
    public void testRemoveNonExistingItem() {
        bag.add("item1");
        assertFalse(bag.remove("item2"));
        assertEquals(1, bag.size());
    }

    @Test
    public void testRemoveDuplicateItemRemovesOnlyOne() {
        bag.add("duplicate");
        bag.add("duplicate");
        bag.add("duplicate");
        assertTrue(bag.remove("duplicate"));
        assertEquals(2, bag.size());
        assertTrue(bag.contains("duplicate"));
    }

    // ===== Contains Tests =====
    @Test
    public void testContainsExistingItem() {
        bag.add("item1");
        assertTrue(bag.contains("item1"));
    }

    @Test
    public void testContainsNonExistingItem() {
        bag.add("item1");
        assertFalse(bag.contains("item2"));
    }

    @Test
    public void testContainsAfterRemoval() {
        bag.add("item1");
        bag.remove("item1");
        assertFalse(bag.contains("item1"));
    }

    // ===== Size Tests =====
    @Test
    public void testSizeAfterMultipleOperations() {
        assertEquals(0, bag.size());
        bag.add("item1");
        assertEquals(1, bag.size());
        bag.add("item2");
        assertEquals(2, bag.size());
        bag.remove("item1");
        assertEquals(1, bag.size());
        bag.remove("item2");
        assertEquals(0, bag.size());
    }

    @Test
    public void testSizeWithDuplicates() {
        bag.add("item");
        bag.add("item");
        bag.add("item");
        assertEquals(3, bag.size());
    }

    // ===== isEmpty Tests =====
    @Test
    public void testIsEmptyAfterAddingAndRemoving() {
        bag.add("item1");
        assertFalse(bag.isEmpty());
        bag.remove("item1");
        assertTrue(bag.isEmpty());
    }

    @Test
    public void testIsEmptyAfterAddingMultiple() {
        bag.add("item1");
        bag.add("item2");
        assertFalse(bag.isEmpty());
    }

    // ===== Workflow Tests =====
    @Test
    public void testTypicalWorkflow() {
        // Add some items
        bag.add("apple");
        bag.add("banana");
        bag.add("cherry");
        assertEquals(3, bag.size());

        // Check contents
        assertTrue(bag.contains("banana"));

        // Remove an item
        bag.remove("banana");
        assertFalse(bag.contains("banana"));
        assertEquals(2, bag.size());

        // Add more items
        bag.add("date");
        assertEquals(3, bag.size());
    }

    @Test
    public void testBuildAndQueryBag() {
        String[] fruits = {"apple", "banana", "cherry", "date", "elderberry"};

        for (String fruit : fruits) {
            bag.add(fruit);
        }

        assertEquals(5, bag.size());

        for (String fruit : fruits) {
            assertTrue(bag.contains(fruit));
        }
    }

    // ===== Type Tests =====
    @Test
    public void testBagWithIntegers() {
        Bag<Integer> intBag = new Bag<>();
        intBag.add(1);
        intBag.add(2);
        intBag.add(3);

        assertEquals(3, intBag.size());
        assertTrue(intBag.contains(2));
        assertTrue(intBag.remove(2));
        assertEquals(2, intBag.size());
    }

    @Test
    public void testBagWithDoubles() {
        Bag<Double> doubleBag = new Bag<>();
        doubleBag.add(1.5);
        doubleBag.add(2.5);
        doubleBag.add(3.5);

        assertEquals(3, doubleBag.size());
        assertTrue(doubleBag.contains(2.5));
    }

    @Test
    public void testAlternatingAddRemove() {
        for (int i = 0; i < 10; i++) {
            bag.add("item" + i);
            if (i % 2 == 0 && i > 0) {
                bag.remove("item" + (i - 1));
            }
        }
        assertTrue(bag.size() > 0);
    }
}