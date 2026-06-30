import java.util.Arrays;
import java.util.Comparator;

class Item {
    int weight;
    int value;
    
    public Item(int weight, int value) {
        this.weight = weight;
        this.value = value;
    }
}

public class FractionalKnapsack {
    
    public static double getMaxValue(Item[] items, int capacity) {
        Arrays.sort(items, new Comparator<Item>() {
            @Override
            public int compare(Item i1, Item i2) {
                double r1 = (double) i1.value / i1.weight;
                double r2 = (double) i2.value / i2.weight;
                return Double.compare(r2, r1);
            }
        });

        double totalValue = 0d;
        
        for (Item item : items) {
            if (capacity - item.weight >= 0) {
                capacity -= item.weight;
                totalValue += item.value;
            } else {
                totalValue += item.value * ((double) capacity / item.weight);
                break;
            }
        }
        return totalValue;
    }

    public static void main(String[] args) {
        Item[] items = {new Item(10, 60), new Item(20, 100), new Item(30, 120)};
        int capacity = 50;
        System.out.println("Maximum value: " + getMaxValue(items, capacity));
    }
}
