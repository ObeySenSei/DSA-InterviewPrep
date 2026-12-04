package DFS;
import java.util.ArrayList;

public class DFSDisconnectedGraphs {

    public static void dfs (int current, ArrayList<ArrayList<Integer>> graph, boolean[] visited){

        visited[current] = true;
        System.out.print(current + " ");

        for (int neighbour : graph.get(current)){
            if(!visited[neighbour]){
                dfs(neighbour,graph,visited);
            }
        }
    }

    public static int countDisconnectedGraphs(int vertices,ArrayList<ArrayList<Integer>> graph){

        boolean[] visited = new boolean[vertices];
        int count = 0;

        for(int i = 0; i<vertices; i++){
            if(!visited[i]){
                count++;
                dfs(i, graph, visited);
            }
        }
        return count;
    }

    public static void main(String[] args) {
        int vertex = 7;
        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();

        for(int i = 0; i < vertex; i++){
            graph.add(new ArrayList<>());
        }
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

        // Parameters for Method 1
        boolean[] visited = new boolean [vertex];
        dfs(0,graph,visited);

        // Parameters for Method 2
        int components = countDisconnectedGraphs(vertex, graph);
        System.out.println("\nNumber of connected components: " + components);

    }
}

/**

 Depth First Search is a graph traversal algorithm that explores a path as deeply as possible before backtracking.
 It can be implemented using recursion or an explicit stack.
 We maintain a visited array to avoid revisiting nodes and handle cycles.
 For disconnected graphs, we iterate through all vertices and initiate DFS whenever we encounter an unvisited vertex.


 */
