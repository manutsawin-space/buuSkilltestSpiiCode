import java.util.Scanner;
class QueueArray implements Queue {
    private final Object[] data;
    private int front = 0, back = 0;
    QueueArray(int capacity) { data = new Object[capacity]; }
    public boolean isEmpty() { return front == back; }
    public boolean isFull() { return back == data.length; }
    public int size() { return back - front; }
    public void enqueue(Object value) {
        if (isFull()) throw new ArrayIndexOutOfBoundsException("is full");
        data[back++] = value;
    }
    public Object dequeue() {
        Object value = peek();
        data[front++] = null;
        if (front == back) { front = 0; back = 0; }
        return value;
    }
    public Object peek() {
        if (isEmpty()) throw new ArrayIndexOutOfBoundsException("is empty");
        return data[front];
    }
    public void show() {
        StringBuilder s = new StringBuilder("[");
        for (int i = 0; i < data.length; i++) {
            if (i > 0) s.append(", ");
            s.append(i).append("=>").append(data[i]);
        }
        System.out.println(s.append("]"));
    }
}
public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        QueueArray q = new QueueArray(sc.nextInt());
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
                    case 7: System.out.println(q.isFull() ? "is full" : "not full"); break;
                }
            } catch (ArrayIndexOutOfBoundsException e) { System.out.println(e.getMessage()); }
        }
    }
}
