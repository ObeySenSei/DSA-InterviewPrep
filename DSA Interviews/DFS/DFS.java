package DFS;

import java.util.*;

public class DFS {

    public static void dfs(int current, ArrayList<ArrayList<Integer>> graph, boolean[] visited) {

        visited[current] = true;           // Mark current node as visited
        System.out.print(current + " ");   // Print current node

        ///  Visit all adjacent nodes
        for (int neighbor : graph.get(current)) {

            if (!visited[neighbor]) {
                dfs(neighbor, graph, visited);
            }
        }
    }

    public static void main(String[] args) {

        int vertices = 7;

        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();

        for (int i = 0; i < vertices; i++) {      // Initialize adjacency list
            graph.add(new ArrayList<>());
        }

        // Add edges (undirected graph)
        graph.get(0).add(1);
        graph.get(1).add(0);

        graph.get(0).add(2);
        graph.get(2).add(0);

        graph.get(1).add(3);
        graph.get(3).add(1);

        graph.get(1).add(4);
        graph.get(4).add(1);

        graph.get(2).add(5);
        graph.get(5).add(2);

        graph.get(2).add(6);
        graph.get(6).add(2);

        boolean[] visited = new boolean[vertices];

        // Start DFS.DFS from node 0
        dfs(0, graph, visited);
    }
}
