import java.io.BufferedInputStream;
import java.io.BufferedWriter;
import java.io.OutputStreamWriter;
import java.util.Arrays;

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

    public static void main(String[] args) throws Exception {
        FastScanner input = new FastScanner();
        String first = input.next();
        if (first == null) return;
        int vertices = Integer.parseInt(first);
        int queries = input.nextInt();
        BufferedWriter out = new BufferedWriter(new OutputStreamWriter(System.out));
        DirectedWeightedGraphMatrix graph = new DirectedWeightedGraphMatrix(vertices, out);

        for (int i = 0; i < queries; i++) {
            String command = input.next();
            switch (command) {
                case "ADD_EDGE": graph.addEdge(input.nextInt(), input.nextInt(), input.nextInt()); break;
                case "REMOVE_EDGE": graph.removeEdge(input.nextInt(), input.nextInt()); break;
                case "HAS_EDGE":
                    out.write(graph.hasEdge(input.nextInt(), input.nextInt()) ? "TRUE" : "FALSE");
                    out.newLine();
                    break;
                case "GET_NEIGHBORS": graph.getNeighbors(input.nextInt()); break;
                case "DEGREE":
                    out.write(Integer.toString(graph.getDegree(input.nextInt())));
                    out.newLine();
                    break;
                case "PRINT_MATRIX": graph.printMatrix(); break;
                case "BFS": graph.bfs(input.nextInt()); break;
                case "DFS": graph.dfs(input.nextInt()); break;
                case "SHORTEST_PATH": graph.shortestPath(input.nextInt(), input.nextInt()); break;
                default: throw new IllegalArgumentException("Unknown command: " + command);
            }
        }
        out.flush();
    }
}

class DirectedWeightedGraphMatrix {
    private final int[][] matrix;
    private final int vertices;
    private final BufferedWriter out;

    DirectedWeightedGraphMatrix(int vertices, BufferedWriter out) {
        this.vertices = vertices;
        this.matrix = new int[vertices][vertices];
        this.out = out;
    }

    void addEdge(int from, int to, int weight) {
        matrix[from][to] = weight;
    }

    void removeEdge(int from, int to) {
        matrix[from][to] = 0;
    }

    boolean hasEdge(int from, int to) {
        return matrix[from][to] != 0;
    }

    void getNeighbors(int from) throws java.io.IOException {
        boolean found = false;
        for (int to = 0; to < vertices; to++) {
            if (hasEdge(from, to)) {
                if (found) out.write(' ');
                out.write(Integer.toString(to));
                found = true;
            }
        }
        if (!found) out.write("EMPTY");
        out.newLine();
    }

    int getDegree(int from) {
        int degree = 0;
        for (int to = 0; to < vertices; to++) {
            if (hasEdge(from, to)) degree++;
        }
        return degree;
    }

    void printMatrix() throws java.io.IOException {
        for (int from = 0; from < vertices; from++) {
            for (int to = 0; to < vertices; to++) {
                if (to > 0) out.write(' ');
                out.write(Integer.toString(matrix[from][to]));
            }
            out.newLine();
        }
    }

    void bfs(int start) throws java.io.IOException {
        boolean[] visited = new boolean[vertices];
        int[] queue = new int[vertices];
        int head = 0, tail = 0;
        visited[start] = true;
        queue[tail++] = start;
        boolean first = true;

        while (head < tail) {
            int from = queue[head++];
            if (!first) out.write(' ');
            out.write(Integer.toString(from));
            first = false;
            for (int to = 0; to < vertices; to++) {
                if (hasEdge(from, to) && !visited[to]) {
                    visited[to] = true;
                    queue[tail++] = to;
                }
            }
        }
        out.newLine();
    }

    void dfs(int start) throws java.io.IOException {
        boolean[] visited = new boolean[vertices];
        StringBuilder order = new StringBuilder();
        dfsVisit(start, visited, order);
        out.write(order.toString());
        out.newLine();
    }

    private void dfsVisit(int from, boolean[] visited, StringBuilder order) {
        visited[from] = true;
        if (order.length() > 0) order.append(' ');
        order.append(from);
        for (int to = 0; to < vertices; to++) {
            if (hasEdge(from, to) && !visited[to]) {
                dfsVisit(to, visited, order);
            }
        }
    }

    void shortestPath(int start, int target) throws java.io.IOException {
        long[] distance = new long[vertices];
        int[] previous = new int[vertices];
        boolean[] settled = new boolean[vertices];
        Arrays.fill(distance, Long.MAX_VALUE);
        Arrays.fill(previous, -1);
        distance[start] = 0;

        for (int step = 0; step < vertices; step++) {
            int from = -1;
            for (int node = 0; node < vertices; node++) {
                if (!settled[node] && (from < 0 || distance[node] < distance[from])) {
                    from = node;
                }
            }
            if (from < 0 || distance[from] == Long.MAX_VALUE || from == target) break;
            settled[from] = true;
            for (int to = 0; to < vertices; to++) {
                int weight = matrix[from][to];
                if (weight > 0 && !settled[to] && distance[from] + weight < distance[to]) {
                    distance[to] = distance[from] + weight;
                    previous[to] = from;
                }
            }
        }

        if (distance[target] == Long.MAX_VALUE) {
            out.write("NO_PATH");
            out.newLine();
            return;
        }

        int[] reverse = new int[vertices];
        int length = 0;
        for (int node = target; node != -1; node = previous[node]) {
            reverse[length++] = node;
        }
        for (int i = length - 1; i >= 0; i--) {
            if (i < length - 1) out.write(' ');
            out.write(Integer.toString(reverse[i]));
        }
        out.newLine();
    }
}
