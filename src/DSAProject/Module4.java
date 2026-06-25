package DSAProject;
import java.util.*;

public class Module4 {

    static class Edge {
        int dest, weight;

        Edge(int dest, int weight) {
            this.dest = dest;
            this.weight = weight;
        }
    }

    static class Graph {
        int V;
        List<List<Edge>> adj;

        public Graph(int V) {
            this.V = V;
            adj = new ArrayList<>();
            for (int i = 0; i < V; i++)
                adj.add(new ArrayList<>());
        }

        public void addEdge(int src, int dest, int weight) {
            adj.get(src).add(new Edge(dest, weight));
            adj.get(dest).add(new Edge(src, weight));
        }

        // Dijkstra
        public void dijkstra(int src) {
            int[] dist = new int[V];
            Arrays.fill(dist, Integer.MAX_VALUE);
            dist[src] = 0;

            PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));
            pq.add(new int[]{src, 0});

            while (!pq.isEmpty()) {
                int[] cur = pq.poll();
                int u = cur[0];
                int d = cur[1];

                if (d > dist[u]) continue;

                for (Edge e : adj.get(u)) {
                    int v = e.dest;
                    int w = e.weight;

                    if (dist[u] + w < dist[v]) {
                        dist[v] = dist[u] + w;
                        pq.add(new int[]{v, dist[v]});
                    }
                }
            }

            System.out.println("Dijkstra from " + src + ":");
            for (int i = 0; i < V; i++) {
                System.out.println(src + " -> " + i + " = " + dist[i]);
            }
        }

        // Bellman Ford
        public void bellmanFord(int src) {
            int[] dist = new int[V];
            Arrays.fill(dist, Integer.MAX_VALUE);
            dist[src] = 0;

            List<int[]> edges = new ArrayList<>();
            for (int u = 0; u < V; u++) {
                for (Edge e : adj.get(u)) {
                    edges.add(new int[]{u, e.dest, e.weight});
                }
            }

            for (int i = 1; i < V; i++) {
                for (int[] e : edges) {
                    int u = e[0], v = e[1], w = e[2];
                    if (dist[u] != Integer.MAX_VALUE && dist[u] + w < dist[v]) {
                        dist[v] = dist[u] + w;
                    }
                }
            }

            System.out.println("Bellman Ford from " + src + ":");
            for (int i = 0; i < V; i++) {
                System.out.println(src + " -> " + i + " = " + dist[i]);
            }
        }

        // Floyd Warshall
        public void floydWarshall() {
            int INF = 99999;
            int[][] dist = new int[V][V];

            for (int i = 0; i < V; i++) {
                for (int j = 0; j < V; j++) {
                    if (i == j) dist[i][j] = 0;
                    else dist[i][j] = INF;
                }
            }

            for (int i = 0; i < V; i++) {
                for (Edge e : adj.get(i)) {
                    dist[i][e.dest] = Math.min(dist[i][e.dest], e.weight);
                }
            }

            for (int k = 0; k < V; k++) {
                for (int i = 0; i < V; i++) {
                    for (int j = 0; j < V; j++) {
                        if (dist[i][k] != INF && dist[k][j] != INF &&
                            dist[i][k] + dist[k][j] < dist[i][j]) {
                            dist[i][j] = dist[i][k] + dist[k][j];
                        }
                    }
                }
            }

            System.out.println("Floyd Warshall Matrix:");
            for (int i = 0; i < V; i++) {
                for (int j = 0; j < V; j++) {
                    if (dist[i][j] == INF) System.out.print("INF ");
                    else System.out.print(dist[i][j] + " ");
                }
                System.out.println();
            }
        }
    }

    // Topological Sort
    static class TopologicalGraph {
        int V;
        List<List<Integer>> adj;

        public TopologicalGraph(int V) {
            this.V = V;
            adj = new ArrayList<>();
            for (int i = 0; i < V; i++)
                adj.add(new ArrayList<>());
        }

        public void addEdge(int u, int v) {
            adj.get(u).add(v);
        }

        void topologicalSortUtil(int v, boolean[] visited, Stack<Integer> stack) {
            visited[v] = true;
            for (int n : adj.get(v)) {
                if (!visited[n])
                    topologicalSortUtil(n, visited, stack);
            }
            stack.push(v);
        }

        public void topologicalSort() {
            Stack<Integer> stack = new Stack<>();
            boolean[] visited = new boolean[V];

            for (int i = 0; i < V; i++) {
                if (!visited[i])
                    topologicalSortUtil(i, visited, stack);
            }

            System.out.print("Topological Sort: ");
            while (!stack.isEmpty())
                System.out.print(stack.pop() + " ");
            System.out.println();
        }
    }
}