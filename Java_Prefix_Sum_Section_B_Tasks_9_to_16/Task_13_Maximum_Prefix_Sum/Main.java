public class Main {
    public static void main(String[] args) {
        int[] arr = {-2, 3, -1, 5, -4};
        int sum = 0;
        int max = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
            if (sum > max) max = sum;
        }
        System.out.println("Maximum Prefix Sum = " + max);
    }
}