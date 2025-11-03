import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

class Item {
    double weight;
    double value;
    boolean divisible;

    double valuePerWeight() {
        return value / weight;
    }
}

public class Assig3 {

    // Comparator to sort items by value-to-weight ratio (descending)
    static class ValuePerWeightComparator implements Comparator<Item> {
        @Override
        public int compare(Item a, Item b) {
            return Double.compare(b.valuePerWeight(), a.valuePerWeight());
        }
    }

    // Fractional Knapsack function
    public static double fractionalKnapsack(double capacity, List<Item> items) {
        // Sort items by value-to-weight ratio
        items.sort(new ValuePerWeightComparator());

        double totalValue = 0.0;
        double remainingWeight = capacity;

        for (Item item : items) {
            if (remainingWeight <= 0) break;

            if (item.divisible) {
                double weightTaken = Math.min(remainingWeight, item.weight);
                totalValue += weightTaken * (item.value / item.weight);
                remainingWeight -= weightTaken;
            } else {
                if (item.weight <= remainingWeight) {
                    totalValue += item.value;
                    remainingWeight -= item.weight;
                }
            }
        }

        return totalValue;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the capacity of the boat: ");
        double capacity = sc.nextDouble();

        System.out.print("Enter the number of different relief items: ");
        int n = sc.nextInt();

        List<Item> items = new ArrayList<>();

        System.out.println("Enter each item's weight, its value, and isDivisible (1 for yes, 0 for no):");
        for (int i = 0; i < n; i++) {
            Item item = new Item();
            item.weight = sc.nextDouble();
            item.value = sc.nextDouble();
            int div = sc.nextInt();
            item.divisible = (div == 1);
            items.add(item);
        }

        double maxUtility = fractionalKnapsack(capacity, items);
        System.out.printf("Maximum total utility value the boat can carry: %.2f%n", maxUtility);
    }
}