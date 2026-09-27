public class StackArray implements Stack {
    Object[] arr_stack;
    int top;
    int max;

    StackArray(int size) {
        arr_stack = new Object[size];
        max = size;
        top = -1;
    }

    @Override
    public void push(Object value) {
        if (isFull()) {
            throw new ArrayStoreException("is full");
        }
        arr_stack[++top] = value;
    }

    @Override
    public Object pop() {
        if (isEmpty()) {
            throw new ArrayIndexOutOfBoundsException("is empty");
        }
        Object value = arr_stack[top];
        arr_stack[top] = null;
        top--;
        return value;
    }

    @Override
    public Object peek() {
        if (isEmpty()) {
            throw new ArrayIndexOutOfBoundsException("is empty");
        }
        return arr_stack[top];
    }

    @Override
    public int size() {
        return top + 1;
    }

    @Override
    public void show() {
        System.out.print("[");
        for (int i = 0; i < max; i++) {
            System.out.print(i + "=>" + (arr_stack[i] == null ? "null" : arr_stack[i]));
            if (i < max - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }

    @Override
    public boolean isEmpty() {
        return top == -1;
    }

    public boolean isFull() {
        return top == max - 1;
    }
}
