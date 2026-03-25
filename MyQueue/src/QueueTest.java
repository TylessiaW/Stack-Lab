public class QueueTest {

    public static void main(String[] args) {
        LinkedQueue<Integer> intQ = new LinkedQueue<>();

        for (int i = 0; i < 10; i++) {
            intQ.enqueue(i);
        }
    }
}