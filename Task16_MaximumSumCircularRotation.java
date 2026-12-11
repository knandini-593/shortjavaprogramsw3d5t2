public class Task16_MaximumSumCircularRotation {
    public static void main(String[] args) {
        int[] a = {8, 3, 1, 2};
        int n = a.length;
        int sum = 0, current = 0;

        for (int i = 0; i < n; i++) {
            sum += a[i];
            current += i * a[i];
        }

        int max = current;

        // Calculate the value for each next circular rotation.
        for (int r = 1; r < n; r++) {
            current = current + sum - n * a[n - r];
            if (current > max) max = current;
        }

        System.out.println("Maximum rotation sum: " + max);
    }
}
