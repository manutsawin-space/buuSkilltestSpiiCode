import java.util.Scanner;

interface Stack {
    void push(Object value);
    Object pop();
    Object peek();
    int size();
    void show();
    boolean isEmpty();
}

class StackLink implements Stack {
    private class Node {
        Object data;
        Node next;

        Node(Object data) {
            this.data = data;
            this.next = null;
        }
    }

    Node top;
    int count;

    StackLink() {
        top = null;
        count = 0;
    }

    @Override
    public void push(Object value) {
        Node newNode = new Node(value);
        newNode.next = top;
        top = newNode;
        count++;
    }

    @Override
    public Object pop() {
        if (isEmpty()) {
            throw new RuntimeException("is empty");
        }
        Object value = top.data;
        top = top.next;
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
        Node current = top;
        int index = count - 1;
        while (current != null) {
            temp[index] = current.data;
            index--;
            current = current.next;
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

public class main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        if (input.hasNextLine()) {
            String checker = input.nextLine();
            while (!checker.equals("exit")) {
                try {
                    System.out.println(infixToPostfix(checker));
                } catch (RuntimeException e) {
                    System.out.println(e.getMessage());
                }
                
                if (input.hasNextLine()) {
                    checker = input.nextLine();
                } else {
                    break;
                }
            }
        }
        input.close();
    }

    static String infixToPostfix(String s) {
        StackLink stack = new StackLink();
        StringBuilder postfix = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (Character.isLetterOrDigit(c)) {
                postfix.append(c);
            } 
            else if (c == '(' || c == '[' || c == '{') {
                stack.push(c);
            } 
            else if (c == ')' || c == ']' || c == '}') {
                char expectedOpen = '(';
                if (c == ']') expectedOpen = '[';
                else if (c == '}') expectedOpen = '{';

                while (!stack.isEmpty() && isOperator((char) stack.peek())) {
                    postfix.append(stack.pop());
                }

                if (stack.isEmpty()) {
                    throw new RuntimeException("not found " + expectedOpen);
                } else {
                    char top = (char) stack.peek();
                    if (top == expectedOpen) {
                        stack.pop();
                    } else {
                        throw new RuntimeException("not found " + expectedOpen);
                    }
                }
            } 
            else if (isOperator(c)) {
                while (!stack.isEmpty() && isOperator((char) stack.peek())) {
                    char topOp = (char) stack.peek();
                    if (precedence(c) <= precedence(topOp)) {
                        postfix.append(stack.pop());
                    } else {
                        break;
                    }
                }
                stack.push(c);
            }
        }

        while (!stack.isEmpty()) {
            char top = (char) stack.pop();
            if (top == '(' || top == '[' || top == '{') {
                char missingClose = ')';
                if (top == '[') missingClose = ']';
                else if (top == '{') missingClose = '}';
                throw new RuntimeException("not found " + missingClose);
            }
            postfix.append(top);
        }

        return postfix.toString();
    }

    static boolean isOperator(char c) {
        return c == '+' || c == '-' || c == '*' || c == '/' || c == '^';
    }

    static int precedence(char c) {
        switch (c) {
            case '+':
            case '-':
                return 1;
            case '*':
            case '/':
                return 2;
            case '^':
                return 3;
        }
        return -1;
    }
}
