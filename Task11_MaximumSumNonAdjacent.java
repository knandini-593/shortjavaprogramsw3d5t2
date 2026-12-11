public class Task11_MaximumSumNonAdjacent {
    public static void main(String[] args) {
        int[] a = {3, 2, 7, 10};
        int prev2 = 0, prev1 = 0;

        for (int i = 0; i < a.length; i++) {
            int current = Math.max(prev1, prev2 + a[i]);
            prev2 = prev1;
            prev1 = current;
        }

        System.out.println("Maximum sum: " + prev1);
    }
}
