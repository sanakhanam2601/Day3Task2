public class Main {
    public static void main(String[] args) {
        int[] arr = {2, 4, 6, 8};
        int total = 0;
        for (int x : arr) total += x;

        int left = 0;
        for (int i = 0; i < arr.length; i++) {
            int right = total - left - arr[i];
            System.out.println("Index " + i + ": Left Sum = " + left
                    + ", Right Sum = " + right);
            left += arr[i];
        }
    }
}