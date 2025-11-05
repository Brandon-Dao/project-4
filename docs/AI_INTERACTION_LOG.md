generate a generic class called Bag that implements the Container interface below. The Container interface included in the template is defined as follows:

public interface Container<E> extends Iterable<E> {
void add(E item);
boolean remove(E item);
boolean contains(E item);
int size();
boolean isEmpty();
}


Your Bag implementation must use the Java ArrayList as the backing data structure



Do not change or add to the Container interface.

generate comprehensive unit tests for your Bag implementation. The tests should cover edge cases, normal operations, and the iterator functionality.

// _____

generate comprehensive unit tests for your Bag implementation. The tests should cover edge cases, normal operations, and the iterator functionality.
 - I don't know if i should keep all my test in one class or not but for organization i generated 3 separate classes for my tests. 

//____
- Here is my promped for my tests:

generate edge cases, normal operations, and the iterator functionality as seperate classes

// _____

implement the forEach and spliterator methods of the Iterable interface

// _____

java.lang.IllegalStateException
at java.base/java.util.Spliterator.getComparator(Spliterator.java:471)
at com.example.iterable.BagForEachAndSpliteratorTest.testSpliteratorComparator(BagForEachAndSpliteratorTest.java:505)
at java.base/java.lang.reflect.Method.invoke(Method.java:580)
at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)

im getting this error im not sure what it means so could you explain whats happening and how i should fix it

-- issue resolved 
