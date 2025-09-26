package myPackage;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;
//Using JUnit 4
public class DoublyLinkedListTest {
     DoublyLinkedList<Integer> list;

    @Before
    public void setUp() {
        list = new DoublyLinkedList<>();
    }

    @Test
    public void testAddFirstAndLast() {
        list.addFirst(10);
        list.addLast(20);
        assertEquals((Integer)10, list.get(0));
        assertEquals((Integer)20, list.get(1));
    }

    @Test
    public void testRemove() {
        list.addLast(10);
        list.addLast(20);
        assertEquals((Integer)10, list.removeFirst());
        assertEquals((Integer)20, list.removeLast());
    }

    @Test
    public void testInsertDelete() {
        list.addLast(10);
        list.addLast(30);
        list.insertAtIndex(1, 20);
        assertEquals((Integer)20, list.get(1));
        assertEquals((Integer)20, list.deleteAtIndex(1));
        assertEquals((Integer)30, list.get(1));
    }

    @Test
    public void testContains() {
        list.addLast(10);
        assertTrue(list.contains(10));
        assertFalse(list.contains(99));
    }

    @Test
    public void testReverse() {
        list.addLast(10);
        list.addLast(20);
        list.addLast(30);
        list.reverse();
        assertEquals((Integer)30, list.get(0));
        assertEquals((Integer)10, list.get(2));
    }

    @Test
    public void testSwapNodes() {
        list.addLast(10);
        list.addLast(20);
        list.addLast(30);
        list.addLast(40);
        list.swapNodes(1, 3);
        assertEquals((Integer)40, list.get(1));
        assertEquals((Integer)20, list.get(3));
    }

    @Test(expected = IndexOutOfBoundsException.class)
    public void testInvalidIndex() {
        list.get(5); // should throw
    }
}
