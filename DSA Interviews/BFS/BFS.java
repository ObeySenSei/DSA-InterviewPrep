package BFS;
import java.util.*;

public class BFS {

    public static void bfs(int vertices, ArrayList<ArrayList<Integer>> graph, int source) {

        Queue<Integer> queue = new LinkedList<>();
        boolean[] visited = new boolean[vertices];

        visited[source] = true;                      ///  Mark src / root as visited.  int vertices:  Total number of nodes in the graph.  int source:	The node from which BFS starts
        queue.add(source);                           ///  Add root to queue

        while (!queue.isEmpty()) {

            int current = queue.poll();                 // Remove the front node
            System.out.print(current + " ");            // Print the current node


            for (int neighbor : graph.get(current)) {   // Then visit all the adjacent nodes

                if (!visited[neighbor]) {               // Only when a neighbor is not visited
                    visited[neighbor] = true;

                    queue.add(neighbor);                // add the neighbor node, i.e, 1...then 2
                }
            }
        }
    }

    public static void main(String[] args) {

        int vertices = 7;

        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();

        // Create adjacency list
        for (int i = 0; i < vertices; i++) {
            graph.add(new ArrayList<>());          /// Create an empty list at index 0,1,2,3,4,5,6 respectively. Each node needs its own list.
        }

        // Add edges
        graph.get(0).add(1);      //  graph.get(0) → get the list belonging to node 0. add(1) → add node 1 to that list.
        graph.get(0).add(2);      //  Node 0's list becomes: [1, 2]

        graph.get(1).add(3);
        graph.get(1).add(4);

        graph.get(2).add(5);
        graph.get(2).add(6);

        // Start BFS from node 0
        bfs(vertices, graph, 0);
    }
}


/**

 Queue<Integer> queue = new LinkedList<>();
 This line is VERY important.

 Let's break it apart:
 - Queue → a data structure that follows FIFO.
 - Integer → the queue stores integer values (node numbers).
 - queue → the variable name.
 - new LinkedList<>() → creates an actual queue object.

 The first person to enter the queue is the first person to leave. Node 1 enters, then leaves.


 boolean[] visited = new boolean[vertices];
 This creates a boolean array of size 7. Since vertices = 7,
 Java creates: visited = [false, false, false, false, false, false, false]


 Why?
 We need to remember which nodes we've already visited.
 Otherwise, in a graph with cycles, BFS could keep visiting the same nodes forever.


 visited[source] = true;   Marking the source node
 When source = 0, Java effectively executes: visited[0] = true;


 Our array now becomes:
 Index:    0      1      2      3      4      5      6
         true   false  false  false  false  false  false



 for (int neighbor : graph.get(0))
 Remember how we created the graph? graph.get(0).add(1); graph.get(0).add(2);
 Therefore: graph.get(0) = [1, 2]

 The for-each loop will execute twice.

 First execution of the for-each loop
 int neighbor = 1;
 Java checks:     if (!visited[neighbor])
 Which becomes:  if (!visited[1])
 Currently:      visited[1] = false;      So: !false = true;


 Java enters the if block -  visited[neighbor] = true; Becomes: visited[1] = true;
 Now: visited = [true, true, false, false, false, false, false]
 Next: queue.add(neighbor); Becomes:queue.add(1);
 Queue: [1]


 Second execution of the for-each loop
 Now Java takes the next value from the list [1, 2].
 neighbor = 2;

 Check:  if (!visited[2])  Since visited[2] = false, the condition is true.
 Then:   visited[2] = true; queue.add(2);
 Now:    visited = [true, true, true, false, false, false, false]
 queue   = [1, 2]

 */