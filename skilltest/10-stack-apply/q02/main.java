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
                    System.out.println(calculatePostfix(checker));
                } catch (Exception e) {
                    System.out.println("Error");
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

    static int calculatePostfix(String s) {
        if (s == null || s.trim().isEmpty()) {
            throw new RuntimeException("Error");
        }

        StackLink stack = new StackLink();
        String[] tokens = s.split(" ");

        for (String token : tokens) {
            if (token.isEmpty()) {
                continue;
            }

            if (isOperator(token)) {
                if (stack.isEmpty()) {
                    throw new RuntimeException("Error");
                }
                int val2 = (int) stack.pop();
                
                if (stack.isEmpty()) {
                    throw new RuntimeException("Error");
                }
                int val1 = (int) stack.pop();
                
                int result = 0;
                switch (token) {
                    case "+":
                        result = val1 + val2;
                        break;
                    case "-":
                        result = val1 - val2;
                        break;
                    case "*":
                        result = val1 * val2;
                        break;
                    case "/":
                        if (val2 == 0) {
                            throw new RuntimeException("Error");
                        }
                        result = val1 / val2;
                        break;
                    case "^":
                        result = (int) Math.pow(val1, val2);
                        break;
                }
                stack.push(result);
            } else {
                try {
                    int val = Integer.parseInt(token);
                    stack.push(val);
                } catch (NumberFormatException e) {
                    throw new RuntimeException("Error");
                }
            }
        }

        if (stack.isEmpty()) {
            throw new RuntimeException("Error");
        }
        
        int finalResult = (int) stack.pop();
        
        if (!stack.isEmpty()) {
            throw new RuntimeException("Error");
        }

        return finalResult;
    }

    static boolean isOperator(String token) {
        return token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/") || token.equals("^");
    }
}
