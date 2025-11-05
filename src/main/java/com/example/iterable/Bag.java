package com.example.iterable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Spliterator;
import java.util.function.Consumer;

public class Bag<E> implements Container<E> {
    private ArrayList<E> items;

    public Bag() {
        items = new ArrayList<>();
    }

    @Override
    public void add(E item) {
        items.add(item);
    }

    @Override
    public boolean remove(E item) {
        return items.remove(item);
    }

    @Override
    public boolean contains(E item) {
        return items.contains(item);
    }

    @Override
    public int size() {
        return items.size();
    }

    @Override
    public boolean isEmpty() {
        return items.isEmpty();
    }

    @Override
    public Iterator<E> iterator() {
        return items.iterator();
    }

    /**
     * Performs the given action for each element of the Bag until all elements
     * have been processed or the action throws an exception.
     *
     * @param action The action to be performed for each element
     * @throws NullPointerException if the specified action is null
     */
    @Override
    public void forEach(Consumer<? super E> action) {
        items.forEach(action);
    }

    /**
     * Creates a Spliterator over the elements in this Bag.
     * The Spliterator reports Spliterator.SIZED and Spliterator.SUBSIZED.
     *
     * @return a Spliterator over the elements in this Bag
     */
    @Override
    public Spliterator<E> spliterator() {
        return items.spliterator();
    }
}