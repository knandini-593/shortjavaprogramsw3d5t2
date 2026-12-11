public class Task12_MinimumNumberOfJumps {
    public static void main(String[] args) {
        int[] a = {2, 3, 1, 1, 4};
        int jumps = 0, end = 0, farthest = 0;

        for (int i = 0; i < a.length - 1; i++) {
            farthest = Math.max(farthest, i + a[i]);

            if (i == end) {
                if (farthest == end) {
                    System.out.println("Cannot reach the last index");
                    return;
                }
                jumps++;
                end = farthest;
                if (end >= a.length - 1) break;
            }
        }

        System.out.println("Minimum jumps: " + jumps);
    }
}
