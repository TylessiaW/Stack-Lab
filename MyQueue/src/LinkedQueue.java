public class LinkedQueue<T> {

    private Node front;
    private Node back;

    public LinkedQueue() {
        front = null;
        back = null;
    }

    public void enqueue(T newData) {
        Node newNode = new Node(newData);

        if (front == null) {
            front = newNode;
            back = newNode;
        } else {
            back.next = newNode;
            back = newNode;
        }
    }

    public T dequeue() {
        if (front == null) {
            throw new EmptyQueueException("Queue is empty");
        }

        T data = front.data;
        front = front.next;

        if (front == null) {
            back = null;
        }

        return data;
    }

    public T peek() {
        if (front == null) {
            throw new EmptyQueueException("Queue is empty");
        }

        return front.data;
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