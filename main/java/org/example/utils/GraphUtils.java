package org.example.utils;

import java.util.*;

public class GraphUtils {

    // Подсчёт метрик (DFS посещений, релаксаций и т.п.)
    private static long startTime;
    private static int dfsVisits = 0;
    private static int relaxations = 0;

    public static void startTimer() {
        startTime = System.nanoTime();
        dfsVisits = 0;
        relaxations = 0;
    }

    public static void countVisit() {
        dfsVisits++;
    }

    public static void countRelax() {
        relaxations++;
    }

    public static void endTimer(String label) {
        long end = System.nanoTime();
        double ms = (end - startTime) / 1_000_000.0;
        System.out.printf("[%s] time = %.3f ms | DFS = %d | relax = %d%n",
                label, ms, dfsVisits, relaxations);
    }

    // Утилита для печати списка SCC
    public static void printComponents(List<List<Integer>> sccs) {
        for (int i = 0; i < sccs.size(); i++)
            System.out.println("  Component " + (i + 1) + ": " + sccs.get(i));
    }
}
