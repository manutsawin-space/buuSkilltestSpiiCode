public class StackLink implements Stack {

    class node {
        Object data;
        node link;
        node(Object data, node link) {
            this.data = data;
            this.link = link;
        }
    } // end class

    node top;
    int count;

    StackLink() {
        top = null;
        count = 0;
    }

    @Override
    public void push(Object value) {
        node newNode = new node(value, top);
        top = newNode;
        count++;
    }

    @Override
    public Object pop() {
        if (isEmpty()) {
            throw new RuntimeException("is empty");
        }
        Object value = top.data;
        top = top.link;
        count--;
        return value;
    }

    @Override
    public Object peek() {
        if (isEmpty()) {
            throw new RuntimeException("is empty");
        }
        return top.data;
    }

    @Override
    public int size() {
        return count;
    }

    @Override
    public void show() {
      
        Object[] temp = new Object[count];
        node current = top;
        int index = count - 1;
        while (current != null) {
            temp[index] = current.data;
            index--;
            current = current.link;
        }

        System.out.print("[");
        for (int i = 0; i < temp.length; i++) {
            System.out.print(temp[i]);
            if (i < temp.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }

    @Override
    public boolean isEmpty() {
        return top == null;
    }

}
