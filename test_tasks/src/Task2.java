import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

public class Task2 {
    // Direct connection to a neighbor city
    static class Edge {
        final int to;
        final int cost;

        Edge(int to, int cost) {
            this.to = to;
            this.cost = cost;
        }
    }

    // Queue entry: a city and the cost of reaching it from the source
    static class State {
        final int city;
        final int cost;

        State(int city, int cost) {
            this.city = city;
            this.cost = cost;
        }
    }

    static final int INFINITY = Integer.MAX_VALUE; // the cost is not known yet

    static BufferedReader reader;
    static StringTokenizer tokenizer;

    // Returns the next word from the input, skipping empty lines
    static String next() throws IOException {
        while (tokenizer == null || !tokenizer.hasMoreTokens()) {
            String line = reader.readLine();
            if (line == null) {
                throw new IOException("Unexpected end of input");
            }
            tokenizer = new StringTokenizer(line);
        }
        return tokenizer.nextToken();
    }

    static int nextInt() throws IOException {
        return Integer.parseInt(next());
    }

    // Dijkstra's algorithm: returns the minimum cost or -1 if there is no path
    static int findMinCost(List<List<Edge>> graph, int source, int target) {
        // best[i] is the lowest known cost of reaching city i
        int[] best = new int[graph.size()];
        Arrays.fill(best, INFINITY);
        best[source] = 0;

        // The city with the lowest cost is taken first
        PriorityQueue<State> queue =
                new PriorityQueue<>((a, b) -> Integer.compare(a.cost, b.cost));
        queue.add(new State(source, 0));

        while (!queue.isEmpty()) {
            State current = queue.poll();

            // All costs are positive, so this cost can't be improved later
            if (current.city == target) {
                return current.cost;
            }
            // Skipping an outdated entry: a cheaper path was already found
            if (current.cost > best[current.city]) {
                continue;
            }
            // Checking if the path through the current city is cheaper
            for (Edge edge : graph.get(current.city)) {
                int newCost = current.cost + edge.cost;
                if (newCost < best[edge.to]) {
                    best[edge.to] = newCost;
                    queue.add(new State(edge.to, newCost));
                }
            }
        }
        return -1;
    }

    public static void main(String[] args) throws IOException {
        reader = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder output = new StringBuilder();

        int tests = nextInt();
        for (int t = 0; t < tests; t++) {
            int n = nextInt();
            Map<String, Integer> indexByName = new HashMap<>();

            // graph.get(i) is the list of connections of city i
            List<List<Edge>> graph = new ArrayList<>();
            graph.add(new ArrayList<>()); // index 0 is unused, cities start from 1

            for (int city = 1; city <= n; city++) {
                indexByName.put(next(), city);
                int neighbors = nextInt();
                List<Edge> edges = new ArrayList<>();
                for (int i = 0; i < neighbors; i++) {
                    int to = nextInt();
                    int cost = nextInt();
                    edges.add(new Edge(to, cost));
                }
                graph.add(edges);
            }

            int paths = nextInt();
            for (int i = 0; i < paths; i++) {
                int source = indexByName.get(next());
                int target = indexByName.get(next());
                output.append(findMinCost(graph, source, target)).append('\n');
            }
        }
        System.out.print(output);
    }
}