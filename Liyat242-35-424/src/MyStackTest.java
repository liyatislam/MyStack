import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MyStackTest {

    @Test
    void testPushAndTop() {
        MyStack<Integer> stack = new MyStack<>();

        stack.push(10);
        stack.push(20);

        assertEquals(20, stack.top());
    }

    @Test
    void testPop() {
        MyStack<Integer> stack = new MyStack<>();

        stack.push(5);
        stack.push(15);
        stack.pop();

        assertEquals(5, stack.top());
    }

    @Test
    void testIsEmpty() {
        MyStack<Integer> stack = new MyStack<>();

        assertTrue(stack.isEmpty());

        stack.push(100);
        assertFalse(stack.isEmpty());
    }

    @Test
    void testGetSize() {
        MyStack<Integer> stack = new MyStack<>();

        stack.push(1);
        stack.push(2);
        stack.push(3);

        assertEquals(3, stack.getSize());
    }

    @Test
    void testPopOnEmptyStack() {
        MyStack<Integer> stack = new MyStack<>();

        Exception exception = assertThrows(RuntimeException.class, () -> {
            stack.pop();
        });

        assertEquals("Stack is empty!", exception.getMessage());
    }

    @Test
    void testTopOnEmptyStack() {
        MyStack<Integer> stack = new MyStack<>();

        Exception exception = assertThrows(RuntimeException.class, () -> {
            stack.top();
        });

        assertEquals("Stack is empty!", exception.getMessage());
    }
}