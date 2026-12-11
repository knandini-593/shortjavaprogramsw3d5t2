public class Task13_DuplicateAndMissingNumber {
    public static void main(String[] args) {
        int[] a = {1, 2, 2, 4, 5};
        int[] count = new int[a.length + 1];

        for (int i = 0; i < a.length; i++) {
            count[a[i]]++;
        }

        for (int i = 1; i <= a.length; i++) {
            if (count[i] == 2) System.out.println("Duplicate: " + i);
            if (count[i] == 0) System.out.println("Missing: " + i);
        }
    }
}
