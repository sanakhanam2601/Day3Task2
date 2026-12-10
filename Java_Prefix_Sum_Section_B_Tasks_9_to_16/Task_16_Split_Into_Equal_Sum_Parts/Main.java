public class Main {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 3};
        int total = 0;
        for (int x : arr) total += x;

        int left = 0;
        boolean found = false;

        // Stop before the last element so both parts are non-empty
        for (int i = 0; i < arr.length - 1; i++) {
            left += arr[i];
            int right = total - left;

            if (left == right) {
                System.out.println("Can be split after index " + i);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Cannot split into two equal sum parts");
        }
    }
}