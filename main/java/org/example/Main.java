package org.example;

import org.example.graph.*;
import org.example.graph.scc.*;
import org.example.graph.topo.*;
import org.example.graph.dagsp.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        Graph g = new Graph("tasks.json");
        System.out.println("Loaded graph with " + g.n + " nodes and " + g.edges.size() + " edges");


        List<List<Integer>> sccs = SCCFinder.findSCCs(g);
        System.out.println("\nSCCs:");
        for (int i = 0; i < sccs.size(); i++)
            System.out.println("  " + (i + 1) + ": " + sccs.get(i));

        Map<Integer, Integer> map = SCCFinder.mapComponents(sccs);
        List<List<Integer>> dag = SCCFinder.buildCondensation(g, map);

        List<Integer> order = TopologicalSorter.sort(dag);
        System.out.println("\nTopological order of components: " + order);

        DAGShortestPaths.analyze(g);
    }
}
