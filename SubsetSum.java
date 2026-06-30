import java.util.ArrayList;
import java.util.List;

public class SubsetSum {
    
    public static boolean findSubset(int[] arr, int n, int sum, List<Integer> subset) {
        if (sum == 0) return true;
        if (n == 0) return false;

        if (arr[n - 1] > sum) {
            return findSubset(arr, n - 1, sum, subset);
        }

        subset.add(arr[n - 1]);
        if (findSubset(arr, n - 1, sum - arr[n - 1], subset)) {
            return true;
        }

        subset.remove(subset.size() - 1);
        return findSubset(arr, n - 1, sum, subset);
    }

    public static void main(String[] args) {
        int[] arr = {2, 3, 7, 8, 10};
        int target = 11;
        List<Integer> subset = new ArrayList<>();

        if (findSubset(arr, arr.length, target, subset)) {
            System.out.println("Subset exists: " + subset);
        } else {
            System.out.println("No subset exists");
        }
    }
}