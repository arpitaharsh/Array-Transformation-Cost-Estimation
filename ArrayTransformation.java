import java.util.*;

class ArrayTransformation {
    public static int minOperations(int[] a, int z) {
        int n = a.length;

        // Step 1: Check feasibility
        int mod = a[0] % z;
        for (int i = 1; i < n; i++) {
            if (a[i] % z != mod) {
                return -1;
            }
        }

        // Step 2: Convert array
        int[] b = new int[n];
        for (int i = 0; i < n; i++) {
            b[i] = a[i] / z;
        }

        // Step 3: Sort
        Arrays.sort(b);

        // Step 4: Find median
        int median = b[n / 2];

        // Step 5: Count operations
        int operations = 0;
        for (int i = 0; i < n; i++) {
            operations += Math.abs(b[i] - median);
        }

        return operations;
    }

    public static void main(String[] args) {
        int[] a = {2, 4, 6, 8, 10};
        int z = 2;

        System.out.println(minOperations(a, z));
    }
}