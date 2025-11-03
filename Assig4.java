import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Scanner;

public class Assig4 {
    static void dijkstra(int source, List<List<int[]>> graph, int[] dist) {
        int V = graph.size();
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[source] = 0;

        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        pq.offer(new int[]{0, source});

        while(!pq.isEmpty()) {
            int[] curr = pq.poll();
            int d = curr[0], u = curr[1];

            if(d > dist[u]) continue;

            for(int[] edge : graph.get(u)) {
                int v = edge[0], w = edge[1];
                if(dist[v] > dist[u] + w) {
                    dist[v] = dist[u] + w;
                    pq.offer(new int[]{dist[v], v});
                }
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of intersections (vertices): ");
        int V = sc.nextInt();

        System.out.print("Enter number of roads (edges): ");
        int E = sc.nextInt();

        List<List<int[]>> graph = new ArrayList<>();
        for(int i=0; i<V; i++) {
            graph.add(new ArrayList<>());
        }

        System.out.println("Enter edges (u v w): ");
        for(int i=0; i<E; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();
            int w = sc.nextInt();
            graph.get(u).add(new int[]{v, w});
            graph.get(v).add(new int[]{u, w});
        }

        System.out.print("Enter ambulance start location (source): ");
        int source = sc.nextInt();

        System.out.print("Enter number of hospitals: ");
        int H = sc.nextInt();
        int[] hospitals = new int[H];

        System.out.print("Enter hospital nodes: ");
        for(int i=0; i<H; i++) {
            hospitals[i] = sc.nextInt();
        }

        int[] dist = new int[V];
        dijkstra(source, graph, dist);

        int minTime = Integer.MAX_VALUE, nearestHospital = -1;
        for(int h: hospitals) {
            if(dist[h] < minTime) {
                minTime = dist[h];
                nearestHospital = h;
            }
        }

        if(nearestHospital == -1) {
            System.out.println("No hospital reachable");
        } else {
            System.out.println("Nearest hospital is at node " + nearestHospital + " with travel time " + minTime + " minutes");
        }
    }
}