public class Task14_MaximumDistanceSameElements {
    public static void main(String[] args) {
        int[] a = {1, 2, 3, 1, 4, 1};
        int max = 0;

        for (int i = 0; i < a.length; i++) {
            for (int j = i + 1; j < a.length; j++) {
                if (a[i] == a[j] && j - i > max) {
                    max = j - i;
                }
            }
        }

        System.out.println("Maximum distance: " + max);
    }
}
