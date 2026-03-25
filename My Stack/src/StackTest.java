public class StackTest {
    public static void main(String[] args) {
        LinkedStack<String> stringStack = new LinkedStack<>();

        stringStack.push("A");
        stringStack.push("B");
        stringStack.push("C");

        
        // This will throw the custom exception
        System.out.println(stringStack.peek());
    }
}