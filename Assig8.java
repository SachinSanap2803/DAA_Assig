
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Assig8 {

    static final int INF = 9999999;

    static int N;                        // Number of cities
    static int[][] cost = new int[10][10];
    static int bestCost = INF;
    static List<Integer> bestPath = new ArrayList<>();

    // Function to return the minimum outgoing edge cost from city i
    static int firstMin(int i) {
        int minVal = INF;
        for (int k = 0; k < N; k++) {
            if (cost[i][k] != 0 && cost[i][k] < minVal) {
                minVal = cost[i][k];
            }
        }
        return minVal;
    }

    // Function to return second minimum outgoing edge cost from city i
    static int secondMin(int i) {
        int first = INF, second = INF;
        for (int j = 0; j < N; j++) {
            if (i == j) {
                continue;
            }

            if (cost[i][j] <= first) {
                second = first;
                first = cost[i][j];
            } else if (cost[i][j] < second && cost[i][j] != first) {
                second = cost[i][j];
            }
        }
        return second;
    }

    // Branch and Bound TSP recursive function
    static void TSP(int currBound, int currWeight, int level, int[] currPath, boolean[] visited) {

        // Base Case: All cities visited
        if (level == N) {
            if (cost[currPath[level - 1]][currPath[0]] != 0) {
                int finalCost = currWeight + cost[currPath[level - 1]][currPath[0]];

                if (finalCost < bestCost) {
                    bestCost = finalCost;
                    bestPath.clear();
                    for (int i = 0; i < N; i++) {
                        bestPath.add(currPath[i]);
                    }
                    bestPath.add(currPath[0]);
                }
            }
            return;
        }

        // Try all possible next cities
        for (int i = 0; i < N; i++) {
            if (cost[currPath[level - 1]][i] != 0 && !visited[i]) {

                int temp = currBound;
                currWeight += cost[currPath[level - 1]][i];

                // Compute new lower bound
                if (level == 1) {
                    currBound -= (firstMin(currPath[level - 1]) + firstMin(i)) / 2; 
                }else {
                    currBound -= (secondMin(currPath[level - 1]) + firstMin(i)) / 2;
                }

                // If promising, recurse
                if (currBound + currWeight < bestCost) {
                    currPath[level] = i;
                    visited[i] = true;

                    TSP(currBound, currWeight, level + 1, currPath, visited);
                }

                // Backtrack
                currWeight -= cost[currPath[level - 1]][i];
                currBound = temp;

                Arrays.fill(visited, false);
                for (int j = 0; j < level; j++) {
                    visited[currPath[j]] = true;
                }
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of cities: ");
        N = sc.nextInt();

        System.out.println("Enter cost matrix (" + N + "x" + N + "):");
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                cost[i][j] = sc.nextInt();
            }
        }

        int currBound = 0;
        int[] currPath = new int[N + 1];
        boolean[] visited = new boolean[N];

        Arrays.fill(currPath, -1);

        // Compute initial lower bound
        for (int i = 0; i < N; i++) {
            currBound += (firstMin(i) + secondMin(i));
        }

        currBound = (currBound % 2 == 1) ? currBound / 2 + 1 : currBound / 2;

        visited[0] = true;
        currPath[0] = 0;

        // Run TSP
        TSP(currBound, 0, 1, currPath, visited);

        System.out.println("\nMinimum Cost: " + bestCost);
        System.out.print("Optimal Path: ");
        for (int city : bestPath) {
            System.out.print(city + " ");
        }
    }
}