import java.util.Scanner;
class QueueLink implements Queue {
    private static class Node {
        Object value; Node next;
        Node(Object value) { this.value = value; }
    }
    private Node front, back;
    private int count;
    public boolean isEmpty() { return count == 0; }
    public int size() { return count; }
    public void enqueue(Object value) {
        Node node = new Node(value);
        if (isEmpty()) front = node; else back.next = node;
        back = node; count++;
    }
    public Object peek() {
        if (isEmpty()) throw new RuntimeException("is empty");
        return front.value;
    }
    public Object dequeue() {
        Object value = peek();
        front = front.next;
        if (--count == 0) back = null;
        return value;
    }
    public void show() {
        StringBuilder s = new StringBuilder("[");
        for (Node node = front; node != null; node = node.next) {
            if (node != front) s.append(", ");
            s.append(node.value);
        }
        System.out.println(s.append("]"));
    }
}
public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        QueueLink q = new QueueLink();
        while (sc.hasNextInt()) {
            int command = sc.nextInt();
            if (command == -99) break;
            try {
                switch (command) {
                    case 1: q.enqueue(sc.nextInt()); break;
                    case 2: System.out.println(q.dequeue()); break;
                    case 3: System.out.println(q.peek()); break;
                    case 4: System.out.println(q.size()); break;
                    case 5: q.show(); break;
                    case 6: System.out.println(q.isEmpty() ? "is empty" : "not empty"); break;
                }
            } catch (RuntimeException e) { System.out.println(e.getMessage()); }
        }
    }
}
