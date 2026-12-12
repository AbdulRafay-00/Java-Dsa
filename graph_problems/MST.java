package graph_problems;
import java.util.ArrayList;
import java.util.HashSet;

import ImplementationOfUniDirectionalGraph;
public class MST {
    public static void main(String[] args){
        HashSet<Integer> visited = new HashSet<Integer>();
        ArrayList<Edge<Integer>> graph[] = new ArrayList[5];
        ImplementationOfUniDirectionalGraph.createGraph(graph);
        int minSpanningTreeWeight = 0;
        int maxval = 0;
        for (int j = 0; j < graph.length; j++){
            // TODO: Implement MST algorithm
            for(int i = 0; i < graph[j].length; i++){
                if(!visited[i]){
                    visited.contains(graph[j].get(i).dest)
                }
                graph[j].get(i).weight;
                if(graph[j].get(i).weight < maxval){
                    maxval = graph[j].get(i).weight;
                }
            }
            minSpanningTreeWeight += maxval;
            maxval = 0;


        }
    }
}
