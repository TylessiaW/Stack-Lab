public class LinkedStack<T> {

    private Node top;

    public LinkedStack() {
        top = null;
    }

    public void push(T newData) {
        Node newNode = new Node(newData);
        newNode.next = top;
        top = newNode;
    }

    public T pop() {
        if (top == null) {
            throw new EmptyStackException("Stack is empty");
        }

        T data = top.data;
        top = top.next;
        return data;
    }

    public T peek() {
        if (top == null) {
            throw new EmptyStackException("Stack is empty");
        }

        return top.data;
    }

    private class Node {
        T data;
        Node next;

        Node(T data) {
            this.data = data;
            this.next = null;
        }
    }
}