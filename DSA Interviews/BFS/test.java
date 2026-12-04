package BFS;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class test {
    public static void bfs (int vertices, ArrayList<ArrayList<Integer>> list, int source){
        Queue<Integer> q = new LinkedList<>();
        boolean[] visited = new boolean[vertices];

        visited[source] = true;
        q.add(source);                 // add the first/ root node to the queue

        while (!q.isEmpty()){
            int current = q.poll();   // store the value of 0 to find its root node while popping from the front at the same time
            System.out.print(current +  " ");

            for (int neighbour : list.get(current)) {
                if (!visited[neighbour]) {         // If the neighbor nodes of current are not visited
                    visited[neighbour] = true;    //mark em as true
                    q.add(neighbour);             // add the neighbor node, i.e, 1...then 2
                }
            }
        }
    }
    public static void main(String[] args) {
        int vertices = 7;
        ArrayList<ArrayList<Integer>> list = new ArrayList<>();

        for (int i = 0; i < vertices; i++){
            list.add(new ArrayList<>());     // creates an empty list at index 0 - 6. Ever node needs their own lists to check the neighbours they are connected to.
        }
        list.get(0).add(1);
        list.get(0).add(2);
        list.get(1).add(3);
        list.get(1).add(4);
        list.get(2).add(5);
        list.get(2).add(6);

        bfs (vertices,list, 0);

    }
}
