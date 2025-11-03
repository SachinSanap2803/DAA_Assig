import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Random;
import java.util.TimeZone;

class Order {
    String orderId;
    long timestamp;

    public Order(String orderId, long timestamp) {
        this.orderId = orderId;
        this.timestamp = timestamp;
    }
}

public class Assig1 {

    static final int NUM_ORDERS = 1_000_000;

    // Generate random sample orders
    static void generateSampleOrders(List<Order> orders, int n) {
        Calendar baseTime = Calendar.getInstance();
        baseTime.set(2025, Calendar.JUNE, 24, 12, 0, 0);
        long baseMillis = baseTime.getTimeInMillis();

        Random rand = new Random();

        for (int i = 0; i < n; i++) {
            int randomMinutes = rand.nextInt(100_000); // up to ~70 days
            long ts = baseMillis + (randomMinutes * 60L * 1000L);
            orders.add(new Order("ORD" + (i + 1), ts));
        }
    }

    // Merge function for Merge Sort
    static void merge(List<Order> orders, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        Order[] L = new Order[n1];
        Order[] R = new Order[n2];

        for (int i = 0; i < n1; i++)
            L[i] = orders.get(left + i);
        for (int j = 0; j < n2; j++)
            R[j] = orders.get(mid + 1 + j);

        int i = 0, j = 0, k = left;

        while (i < n1 && j < n2) {
            if (L[i].timestamp <= R[j].timestamp)
                orders.set(k++, L[i++]);
            else
                orders.set(k++, R[j++]);
        }

        while (i < n1)
            orders.set(k++, L[i++]);
        while (j < n2)
            orders.set(k++, R[j++]);
    }

    // Merge Sort
    static void mergeSort(List<Order> orders, int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2;
            mergeSort(orders, left, mid);
            mergeSort(orders, mid + 1, right);
            merge(orders, left, mid, right);
        }
    }

    // Print first N orders
    static void printFirstNOrders(List<Order> orders, int n) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'");
        sdf.setTimeZone(TimeZone.getTimeZone("UTC"));

        for (int i = 0; i < n; i++) {
            Order o = orders.get(i);
            System.out.println("Order ID: " + o.orderId + ", Timestamp: " + sdf.format(new Date(o.timestamp)));
        }
    }

    public static void main(String[] args) {
        List<Order> orders = new ArrayList<>(NUM_ORDERS);

        System.out.println("Generating orders...");
        generateSampleOrders(orders, NUM_ORDERS);

        System.out.println("Sorting orders by timestamp...");
        long start = System.currentTimeMillis();
        mergeSort(orders, 0, orders.size() - 1);
        long end = System.currentTimeMillis();

        double timeTaken = (end - start) / 1000.0;
        System.out.printf("Done! Sorted %,d orders in %.2f seconds.%n", NUM_ORDERS, timeTaken);

        System.out.println("\nFirst few sorted orders:");
        printFirstNOrders(orders, Math.min(NUM_ORDERS, 10));
    }
}