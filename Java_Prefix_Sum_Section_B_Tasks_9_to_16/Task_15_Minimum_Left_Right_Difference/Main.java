public class Main {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        int total = 0;
        for (int x : arr) total += x;

        int left = 0;
        int minDifference = Integer.MAX_VALUE;
        int answerIndex = -1;

        for (int i = 0; i < arr.length; i++) {
            int right = total - left - arr[i];
            int difference = Math.abs(left - right);

            if (difference < minDifference) {
                minDifference = difference;
                answerIndex = i;
            }
            left += arr[i];
        }

        System.out.println("Index = " + answerIndex);
        System.out.println("Minimum Difference = " + minDifference);
    }
}