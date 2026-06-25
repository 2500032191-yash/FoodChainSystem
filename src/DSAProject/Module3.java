package DSAProject;
import java.util.*;

public class Module3 {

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

        // BFS
        public void bfs(int start) {
            boolean[] visited = new boolean[V];
            Queue<Integer> q = new LinkedList<>();
            visited[start] = true;
            q.add(start);

            System.out.print("BFS: ");
            while (!q.isEmpty()) {
                int node = q.poll();
                System.out.print(node + " ");

                for (Edge e : adj.get(node)) {
                    if (!visited[e.dest]) {
                        visited[e.dest] = true;
                        q.add(e.dest);
                    }
                }
            }
            System.out.println();
        }

        // DFS
        void dfsUtil(int v, boolean[] visited) {
            visited[v] = true;
            System.out.print(v + " ");
            for (Edge e : adj.get(v)) {
                if (!visited[e.dest])
                    dfsUtil(e.dest, visited);
            }
        }

        public void dfs(int start) {
            boolean[] visited = new boolean[V];
            System.out.print("DFS: ");
            dfsUtil(start, visited);
            System.out.println();
        }

        // Prim MST
        public void primMST() {
            int[] key = new int[V];
            int[] parent = new int[V];
            boolean[] mstSet = new boolean[V];

            Arrays.fill(key, Integer.MAX_VALUE);
            key[0] = 0;
            parent[0] = -1;

            for (int count = 0; count < V - 1; count++) {
                int min = Integer.MAX_VALUE, u = -1;

                for (int v = 0; v < V; v++) {
                    if (!mstSet[v] && key[v] < min) {
                        min = key[v];
                        u = v;
                    }
                }

                mstSet[u] = true;

                for (Edge e : adj.get(u)) {
                    int v = e.dest;
                    if (!mstSet[v] && e.weight < key[v]) {
                        parent[v] = u;
                        key[v] = e.weight;
                    }
                }
            }

            System.out.println("Minimum Spanning Tree:");
            for (int i = 1; i < V; i++) {
                System.out.println(parent[i] + " - " + i + " = " + key[i]);
            }
        }
    }
}