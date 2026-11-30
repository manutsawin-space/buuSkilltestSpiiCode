import java.io.BufferedInputStream;
import java.io.BufferedWriter;
import java.io.OutputStreamWriter;

class MinHeap {
    private final int[] heap;
    private int size;

    MinHeap(int capacity) {
        heap = new int[capacity];
    }

    void push(int value) {
        heap[size] = value;
        heapifyUp(size);
        size++;
    }

    Integer pop() {
        if (size == 0) return null;
        int result = heap[0];
        size--;
        if (size > 0) {
            heap[0] = heap[size];
            heapifyDown(0);
        }
        return result;
    }

    Integer peek() {
        return size == 0 ? null : heap[0];
    }

    void printHeap(BufferedWriter out) throws java.io.IOException {
        if (size == 0) {
            out.write("EMPTY");
        } else {
            for (int i = 0; i < size; i++) {
                if (i > 0) out.write(' ');
                out.write(Integer.toString(heap[i]));
            }
        }
        out.newLine();
    }

    private void heapifyUp(int index) {
        while (index > 0) {
            int parent = (index - 1) / 2;
            if (heap[parent] <= heap[index]) break;
            int temp = heap[parent];
            heap[parent] = heap[index];
            heap[index] = temp;
            index = parent;
        }
    }

    private void heapifyDown(int index) {
        while (2 * index + 1 < size) {
            int child = 2 * index + 1;
            if (child + 1 < size && heap[child + 1] < heap[child]) child++;
            if (heap[index] <= heap[child]) break;
            int temp = heap[index];
            heap[index] = heap[child];
            heap[child] = temp;
            index = child;
        }
    }
}

class MaxHeap {
    private final int[] heap;
    private int size;

    MaxHeap(int capacity) {
        heap = new int[capacity];
    }

    void push(int value) {
        heap[size] = value;
        heapifyUp(size);
        size++;
    }

    Integer pop() {
        if (size == 0) return null;
        int result = heap[0];
        size--;
        if (size > 0) {
            heap[0] = heap[size];
            heapifyDown(0);
        }
        return result;
    }

    Integer peek() {
        return size == 0 ? null : heap[0];
    }

    void printHeap(BufferedWriter out) throws java.io.IOException {
        if (size == 0) {
            out.write("EMPTY");
        } else {
            for (int i = 0; i < size; i++) {
                if (i > 0) out.write(' ');
                out.write(Integer.toString(heap[i]));
            }
        }
        out.newLine();
    }

    private void heapifyUp(int index) {
        while (index > 0) {
            int parent = (index - 1) / 2;
            if (heap[parent] >= heap[index]) break;
            int temp = heap[parent];
            heap[parent] = heap[index];
            heap[index] = temp;
            index = parent;
        }
    }

    private void heapifyDown(int index) {
        while (2 * index + 1 < size) {
            int child = 2 * index + 1;
            if (child + 1 < size && heap[child + 1] > heap[child]) child++;
            if (heap[index] >= heap[child]) break;
            int temp = heap[index];
            heap[index] = heap[child];
            heap[child] = temp;
            index = child;
        }
    }
}

class main {
    private static final class FastScanner {
        private final BufferedInputStream in = new BufferedInputStream(System.in);
        private final byte[] buffer = new byte[1 << 16];
        private int position, length;

        private int read() throws java.io.IOException {
            if (position >= length) {
                length = in.read(buffer);
                position = 0;
                if (length < 0) return -1;
            }
            return buffer[position++];
        }

        String next() throws java.io.IOException {
            int c;
            do { c = read(); } while (c >= 0 && c <= ' ');
            if (c < 0) return null;
            StringBuilder word = new StringBuilder();
            do {
                word.append((char) c);
                c = read();
            } while (c > ' ');
            return word.toString();
        }

        int nextInt() throws java.io.IOException {
            return Integer.parseInt(next());
        }
    }

    private static void writeValue(BufferedWriter out, Integer value) throws java.io.IOException {
        out.write(value == null ? "EMPTY" : value.toString());
        out.newLine();
    }

    public static void main(String[] args) throws Exception {
        FastScanner input = new FastScanner();
        String first = input.next();
        if (first == null) return;
        int count = Integer.parseInt(first);
        MinHeap minHeap = new MinHeap(count);
        MaxHeap maxHeap = new MaxHeap(count);
        BufferedWriter out = new BufferedWriter(new OutputStreamWriter(System.out));

        for (int i = 0; i < count; i++) {
            String command = input.next();
            switch (command) {
                case "PUSH_MIN": minHeap.push(input.nextInt()); break;
                case "PUSH_MAX": maxHeap.push(input.nextInt()); break;
                case "POP_MIN": writeValue(out, minHeap.pop()); break;
                case "POP_MAX": writeValue(out, maxHeap.pop()); break;
                case "PEEK_MIN": writeValue(out, minHeap.peek()); break;
                case "PEEK_MAX": writeValue(out, maxHeap.peek()); break;
                case "PRINT_MIN": minHeap.printHeap(out); break;
                case "PRINT_MAX": maxHeap.printHeap(out); break;
                default: throw new IllegalArgumentException("Unknown command: " + command);
            }
        }
        out.flush();
    }
}
