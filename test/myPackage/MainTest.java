package myPackage;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
//Using JUnit 5
public class MainTest {
    DoublyLinkedList<Integer> list;

    @BeforeEach
    public void setUp() {
        list = new DoublyLinkedList<>();
    }

    @Test
    public void testAddFirstAndLast() {
        list.addFirst(10);
        list.addLast(20);
        assertEquals(10, list.get(0));
        assertEquals(20, list.get(1));
    }

    @Test
    public void testRemove() {
        list.addLast(10); list.addLast(20);
        assertEquals(10, list.removeFirst());
        assertEquals(20, list.removeLast());
    }

    @Test
    public void testInsertDelete() {
        list.addLast(10); list.addLast(30);
        list.insertAtIndex(1, 20);
        assertEquals(20, list.get(1));
        list.deleteAtIndex(1);
        assertEquals(30, list.get(1));
    }

    @Test
    public void testContains() {
        list.addLast(10);
        assertTrue(list.contains(10));
        assertFalse(list.contains(99));
    }

    @Test
    public void testReverse() {
        list.addLast(10); list.addLast(20); list.addLast(30);
        list.reverse();
        assertEquals(30, list.get(0));
        assertEquals(10, list.get(2));
    }

    @Test
    public void testSwapNodes() {
        list.addLast(10); list.addLast(20); list.addLast(30); list.addLast(40);
        list.swapNodes(1, 3);
        assertEquals(40, list.get(1));
        assertEquals(20, list.get(3));
    }

    @Test
    public void testInvalidIndex() {
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(5));
    }
}

