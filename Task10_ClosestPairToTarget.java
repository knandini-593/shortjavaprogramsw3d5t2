import java.util.Arrays;

public class Task10_ClosestPairToTarget {
    public static void main(String[] args) {
        int[] a = {10, 22, 28, 29, 30, 40};
        int k = 54;
        Arrays.sort(a);

        int left = 0, right = a.length - 1;
        int x = a[left], y = a[right], minDiff = Integer.MAX_VALUE;

        while (left < right) {
            int sum = a[left] + a[right];
            int diff = Math.abs(k - sum);

            if (diff < minDiff) {
                minDiff = diff;
                x = a[left];
                y = a[right];
            }

            if (sum < k) left++;
            else if (sum > k) right--;
            else break;
        }

        System.out.println(x + " + " + y + " = " + (x + y));
    }
}
