package com.example.iterable;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Spliterator;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;

/**
 * Tests for forEach and spliterator methods of the Bag class.
 * Covers all aspects of the enhanced Iterable interface implementation.
 */
public class BagForEachAndSpliteratorTest {
    private Bag<String> bag;

    @BeforeEach
    public void setUp() {
        bag = new Bag<>();
    }

    // ===== forEach Tests =====
    @Test
    public void testForEachOnEmptyBag() {
        AtomicInteger count = new AtomicInteger(0);
        bag.forEach(item -> count.incrementAndGet());
        assertEquals(0, count.get());
    }

    @Test
    public void testForEachOnSingleItem() {
        bag.add("item1");
        List<String> processed = new ArrayList<>();
        bag.forEach(processed::add);

        assertEquals(1, processed.size());
        assertEquals("item1", processed.get(0));
    }

    @Test
    public void testForEachOnMultipleItems() {
        bag.add("apple");
        bag.add("banana");
        bag.add("cherry");

        List<String> processed = new ArrayList<>();
        bag.forEach(processed::add);

        assertEquals(3, processed.size());
        assertTrue(processed.contains("apple"));
        assertTrue(processed.contains("banana"));
        assertTrue(processed.contains("cherry"));
    }

    @Test
    public void testForEachWithDuplicates() {
        bag.add("duplicate");
        bag.add("duplicate");
        bag.add("duplicate");

        AtomicInteger count = new AtomicInteger(0);
        bag.forEach(item -> {
            assertEquals("duplicate", item);
            count.incrementAndGet();
        });

        assertEquals(3, count.get());
    }

    @Test
    public void testForEachWithNull() {
        bag.add("item1");
        bag.add(null);
        bag.add("item2");

        AtomicInteger nullCount = new AtomicInteger(0);
        AtomicInteger nonNullCount = new AtomicInteger(0);

        bag.forEach(item -> {
            if (item == null) {
                nullCount.incrementAndGet();
            } else {
                nonNullCount.incrementAndGet();
            }
        });

        assertEquals(1, nullCount.get());
        assertEquals(2, nonNullCount.get());
    }

    @Test
    public void testForEachThrowsNullPointerExceptionForNullAction() {
        bag.add("item1");
        assertThrows(NullPointerException.class, () -> bag.forEach(null));
    }

    @Test
    public void testForEachModifiesExternalState() {
        bag.add("1");
        bag.add("2");
        bag.add("3");

        AtomicInteger sum = new AtomicInteger(0);
        bag.forEach(item -> sum.addAndGet(Integer.parseInt(item)));

        assertEquals(6, sum.get());
    }

    @Test
    public void testForEachWithComplexOperation() {
        bag.add("hello");
        bag.add("world");
        bag.add("test");

        StringBuilder result = new StringBuilder();
        bag.forEach(item -> result.append(item.toUpperCase()).append(" "));

        String output = result.toString().trim();
        assertTrue(output.contains("HELLO"));
        assertTrue(output.contains("WORLD"));
        assertTrue(output.contains("TEST"));
    }

    @Test
    public void testForEachOrderIsConsistent() {
        bag.add("first");
        bag.add("second");
        bag.add("third");

        List<String> firstPass = new ArrayList<>();
        List<String> secondPass = new ArrayList<>();

        bag.forEach(firstPass::add);
        bag.forEach(secondPass::add);

        assertEquals(firstPass, secondPass);
    }

    @Test
    public void testForEachWithLargeDataset() {
        for (int i = 0; i < 10000; i++) {
            bag.add("item" + i);
        }

        AtomicInteger count = new AtomicInteger(0);
        bag.forEach(item -> count.incrementAndGet());

        assertEquals(10000, count.get());
    }

    // ===== Spliterator Tests =====
    @Test
    public void testSpliteratorOnEmptyBag() {
        Spliterator<String> spliterator = bag.spliterator();
        assertNotNull(spliterator);
        assertEquals(0, spliterator.estimateSize());
    }

    @Test
    public void testSpliteratorOnSingleItem() {
        bag.add("item1");
        Spliterator<String> spliterator = bag.spliterator();

        assertEquals(1, spliterator.estimateSize());
        assertTrue(spliterator.hasCharacteristics(Spliterator.SIZED));
    }

    @Test
    public void testSpliteratorEstimateSize() {
        bag.add("item1");
        bag.add("item2");
        bag.add("item3");

        Spliterator<String> spliterator = bag.spliterator();
        assertEquals(3, spliterator.estimateSize());
    }

    @Test
    public void testSpliteratorTryAdvance() {
        bag.add("item1");
        bag.add("item2");

        Spliterator<String> spliterator = bag.spliterator();
        List<String> processed = new ArrayList<>();

        boolean advanced1 = spliterator.tryAdvance(processed::add);
        boolean advanced2 = spliterator.tryAdvance(processed::add);
        boolean advanced3 = spliterator.tryAdvance(processed::add);

        assertTrue(advanced1);
        assertTrue(advanced2);
        assertFalse(advanced3);
        assertEquals(2, processed.size());
    }

    @Test
    public void testSpliteratorForEachRemaining() {
        bag.add("apple");
        bag.add("banana");
        bag.add("cherry");

        Spliterator<String> spliterator = bag.spliterator();
        List<String> processed = new ArrayList<>();

        spliterator.forEachRemaining(processed::add);

        assertEquals(3, processed.size());
        assertTrue(processed.contains("apple"));
        assertTrue(processed.contains("banana"));
        assertTrue(processed.contains("cherry"));
    }

    @Test
    public void testSpliteratorTrySplit() {
        for (int i = 0; i < 100; i++) {
            bag.add("item" + i);
        }

        Spliterator<String> spliterator = bag.spliterator();
        Spliterator<String> split = spliterator.trySplit();

        assertNotNull(split);

        long originalSize = spliterator.estimateSize();
        long splitSize = split.estimateSize();

        assertTrue(originalSize > 0);
        assertTrue(splitSize > 0);
        assertEquals(100, originalSize + splitSize);
    }

    @Test
    public void testSpliteratorCharacteristics() {
        bag.add("item1");
        bag.add("item2");

        Spliterator<String> spliterator = bag.spliterator();

        assertTrue(spliterator.hasCharacteristics(Spliterator.SIZED));
        assertTrue(spliterator.hasCharacteristics(Spliterator.SUBSIZED));
    }

    @Test
    public void testSpliteratorGetExactSizeIfKnown() {
        bag.add("item1");
        bag.add("item2");
        bag.add("item3");

        Spliterator<String> spliterator = bag.spliterator();
        assertEquals(3, spliterator.getExactSizeIfKnown());
    }

    @Test
    public void testSpliteratorWithNull() {
        bag.add("item1");
        bag.add(null);
        bag.add("item2");

        Spliterator<String> spliterator = bag.spliterator();
        List<String> processed = new ArrayList<>();

        spliterator.forEachRemaining(processed::add);

        assertEquals(3, processed.size());
        assertTrue(processed.contains(null));
    }

    @Test
    public void testSpliteratorWithDuplicates() {
        bag.add("duplicate");
        bag.add("duplicate");
        bag.add("duplicate");

        Spliterator<String> spliterator = bag.spliterator();
        AtomicInteger count = new AtomicInteger(0);

        spliterator.forEachRemaining(item -> {
            assertEquals("duplicate", item);
            count.incrementAndGet();
        });

        assertEquals(3, count.get());
    }

    // ===== Stream Tests (using spliterator) =====
    @Test
    public void testStreamFromBag() {
        bag.add("apple");
        bag.add("banana");
        bag.add("cherry");

        Stream<String> stream = StreamSupport.stream(bag.spliterator(), false);
        long count = stream.count();

        assertEquals(3, count);
    }

    @Test
    public void testStreamOperations() {
        bag.add("apple");
        bag.add("banana");
        bag.add("cherry");
        bag.add("apricot");

        Stream<String> stream = StreamSupport.stream(bag.spliterator(), false);
        long aCount = stream.filter(s -> s.startsWith("a")).count();

        assertEquals(2, aCount);
    }

    @Test
    public void testStreamMap() {
        bag.add("hello");
        bag.add("world");

        Stream<String> stream = StreamSupport.stream(bag.spliterator(), false);
        List<String> upperCase = stream.map(String::toUpperCase).toList();

        assertTrue(upperCase.contains("HELLO"));
        assertTrue(upperCase.contains("WORLD"));
    }

    @Test
    public void testStreamReduce() {
        Bag<Integer> intBag = new Bag<>();
        intBag.add(1);
        intBag.add(2);
        intBag.add(3);
        intBag.add(4);
        intBag.add(5);

        Stream<Integer> stream = StreamSupport.stream(intBag.spliterator(), false);
        int sum = stream.reduce(0, Integer::sum);

        assertEquals(15, sum);
    }

    @Test
    public void testParallelStream() {
        for (int i = 0; i < 1000; i++) {
            bag.add("item" + i);
        }

        Stream<String> parallelStream = StreamSupport.stream(bag.spliterator(), true);
        long count = parallelStream.count();

        assertEquals(1000, count);
    }

    @Test
    public void testStreamCollect() {
        bag.add("apple");
        bag.add("banana");
        bag.add("cherry");

        Stream<String> stream = StreamSupport.stream(bag.spliterator(), false);
        List<String> collected = stream.collect(ArrayList::new, ArrayList::add, ArrayList::addAll);

        assertEquals(3, collected.size());
        assertTrue(collected.contains("apple"));
    }

    @Test
    public void testStreamWithNullValues() {
        bag.add("item1");
        bag.add(null);
        bag.add("item2");
        bag.add(null);

        Stream<String> stream = StreamSupport.stream(bag.spliterator(), false);
        long nullCount = stream.filter(item -> item == null).count();

        assertEquals(2, nullCount);
    }

    // ===== Combined forEach and Spliterator Tests =====
    @Test
    public void testForEachAndSpliteratorProduceSameResults() {
        bag.add("apple");
        bag.add("banana");
        bag.add("cherry");

        List<String> forEachResults = new ArrayList<>();
        bag.forEach(forEachResults::add);

        List<String> spliteratorResults = new ArrayList<>();
        bag.spliterator().forEachRemaining(spliteratorResults::add);

        assertEquals(forEachResults, spliteratorResults);
    }

    @Test
    public void testForEachVsSpliteratorPerformance() {
        for (int i = 0; i < 10000; i++) {
            bag.add("item" + i);
        }

        AtomicInteger forEachCount = new AtomicInteger(0);
        bag.forEach(item -> forEachCount.incrementAndGet());

        AtomicInteger spliteratorCount = new AtomicInteger(0);
        bag.spliterator().forEachRemaining(item -> spliteratorCount.incrementAndGet());

        assertEquals(forEachCount.get(), spliteratorCount.get());
        assertEquals(10000, forEachCount.get());
    }

    // ===== Edge Cases =====
    @Test
    public void testForEachAfterModification() {
        bag.add("item1");
        bag.add("item2");

        List<String> firstPass = new ArrayList<>();
        bag.forEach(firstPass::add);

        bag.add("item3");

        List<String> secondPass = new ArrayList<>();
        bag.forEach(secondPass::add);

        assertEquals(2, firstPass.size());
        assertEquals(3, secondPass.size());
    }

    @Test
    public void testSpliteratorAfterModification() {
        bag.add("item1");
        bag.add("item2");

        Spliterator<String> spliterator1 = bag.spliterator();
        assertEquals(2, spliterator1.estimateSize());

        bag.add("item3");

        Spliterator<String> spliterator2 = bag.spliterator();
        assertEquals(3, spliterator2.estimateSize());
    }

    @Test
    public void testForEachWithEmptyString() {
        bag.add("");
        bag.add("item");

        List<String> processed = new ArrayList<>();
        bag.forEach(processed::add);

        assertEquals(2, processed.size());
        assertTrue(processed.contains(""));
    }

    @Test
    public void testSpliteratorTryAdvanceWithConsumer() {
        bag.add("item1");
        bag.add("item2");
        bag.add("item3");

        Spliterator<String> spliterator = bag.spliterator();
        AtomicInteger count = new AtomicInteger(0);

        Consumer<String> consumer = item -> {
            assertNotNull(item);
            count.incrementAndGet();
        };

        while (spliterator.tryAdvance(consumer)) {
            // Continue advancing
        }

        assertEquals(3, count.get());
    }

    @Test
    public void testMultipleSpliterators() {
        bag.add("item1");
        bag.add("item2");
        bag.add("item3");

        Spliterator<String> spliterator1 = bag.spliterator();
        Spliterator<String> spliterator2 = bag.spliterator();

        assertEquals(spliterator1.estimateSize(), spliterator2.estimateSize());

        List<String> list1 = new ArrayList<>();
        List<String> list2 = new ArrayList<>();

        spliterator1.forEachRemaining(list1::add);
        spliterator2.forEachRemaining(list2::add);

        assertEquals(list1, list2);
    }

    @Test
    public void testSpliteratorComparator() {
        bag.add("item1");
        bag.add("item2");

        Spliterator<String> spliterator = bag.spliterator();

        // ArrayList's spliterator is not SORTED, so it shouldn't have SORTED characteristic
        assertFalse(spliterator.hasCharacteristics(Spliterator.SORTED));

        // Only call getComparator() if spliterator is SORTED
        // Calling getComparator() on non-SORTED spliterator throws IllegalStateException
        if (spliterator.hasCharacteristics(Spliterator.SORTED)) {
            assertNotNull(spliterator.getComparator());
        }
    }
}