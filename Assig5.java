import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Assig5 {
    static final int INF = Integer.MAX_VALUE;

    static Map<Integer, List<int[]>> graph = new HashMap<>();

    static int[] findOptimalRoute(int N) {
        int[] dp = new int[N];
        int[] path = new int[N];
        Arrays.fill(dp, INF);
        Arrays.fill(path, -1);
        dp[N - 1] = 0;

        for (int i = N - 2; i >= 0; --i) {
            if (graph.containsKey(i)) {
                for (int[] edge : graph.get(i)) {
                    int next = edge[0];
                    int cost = edge[1];
                    if (dp[next] != INF && cost + dp[next] < dp[i]) {
                        dp[i] = cost + dp[next];
                        path[i] = next;
                    }
                }
            }
        }

        System.out.println("\nSwiftCargo Route Optimization");
        System.out.println("---------------------------------");
        if (dp[0] == INF) {
            System.out.println("No route found from source to destination.");
        } else {
            System.out.println("Minimum Delivery Cost: " + dp[0]);
            System.out.print("Optimal Route Path: ");
            int current = 0;
            while (current != -1) {
                System.out.print(current);
                current = path[current];
                if (current != -1) System.out.print(" -> ");
            }
            System.out.println();
        }
        System.out.println("---------------------------------");
        return dp;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter total number of nodes: ");
        int N = sc.nextInt();
        System.out.print("Enter total number of edges: ");
        int E = sc.nextInt();

        for (int i = 0; i < E; ++i) {
            System.out.print("Edge " + (i + 1) + " (source destination cost): ");
            int u = sc.nextInt();
            int v = sc.nextInt();
            int cost = sc.nextInt();
            graph.computeIfAbsent(u, k -> new ArrayList<>()).add(new int[]{v, cost});
        }

        System.out.print("Enter number of delivery requests to process: ");
        int batchCount = sc.nextInt();
        for (int i = 0; i < batchCount; ++i) {
            System.out.println("\nProcessing Delivery Request #" + (i + 1) + "...");
            findOptimalRoute(N);
        }
        sc.close();
    }
}