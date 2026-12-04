package BFS;
///  Breadth First Search (BFS) in a disconnected graph  + number of connected components if we increment a counter every time
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class BFSDisconnectedGraphsCount {

    public static int bfs(int vertices, ArrayList<ArrayList<Integer>> graph){
        boolean[] visited = new boolean[vertices];   // created a boolean array equivalent to the total no. of vertices to check for visited nodes
        int count = 0;

        for(int i=0; i<vertices; i++){

            if(!visited[i]){

                count++;  // Found a new connected component

                Queue<Integer> q = new LinkedList<>();

                visited[i] = true;
                q.add(i);

                while(!q.isEmpty()){
                    int current = q.poll();
                    System.out.print(current + " ");

                    for(int neighbour : graph.get(current)){      // Then visit all the adjacent nodes
                        if(!visited[neighbour]){                  // When this returns !true = not true, basically false
                            visited[neighbour] = true;

                            q.add(neighbour);
                        }
                    }
                }

            }
        }
        return count;
    }
    public static void main(String[] args) {

        int vertices = 7;
        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();

        for (int i = 0; i < vertices; i++) {
            graph.add(new ArrayList<>());        // initialize the graph with empty indices 0 - 6. Each node will contain their own neighbor values
        }

        // Component 1
        graph.get(0).add(1);
        graph.get(0).add(2);

        // Component 2
        graph.get(3).add(4);
        graph.get(3).add(5);

        // Node 6 is isolated

        int components = bfs(vertices, graph);
        System.out.println("\nNumber of connected components: " + components);
    }
}
/*

Time Complexity: O(V + E)
Space Complexity: O(V)

Breadth First Search can be used to count the number of connected components in an undirected graph.
I maintain a boolean visited array to keep track of visited vertices and use an outer loop to iterate through every vertex in the graph.
Whenever I encounter an unvisited vertex, I increment my component counter and initiate BFS from that vertex using a queue.
BFS visits all vertices connected to that starting vertex, marking them as visited.
When BFS finishes, all vertices belonging to that component have been explored. The outer loop then continues looking for another unvisited vertex.
Every time it finds one, a new connected component has been discovered.
Once all vertices have been checked, the counter gives us the total number of connected components.

Every time we find an unvisited vertex, we start a new BFS, and that BFS explores exactly one connected component.


 */