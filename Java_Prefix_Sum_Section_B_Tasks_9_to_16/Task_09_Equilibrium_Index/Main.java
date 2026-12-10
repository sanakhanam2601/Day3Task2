public class Main {
    public static void main(String[] args) {
        int[] arr = {1, 3, 5, 2, 2};
        int total = 0;
        for (int x : arr) total += x;

        int left = 0;
        int answer = -1;
        for (int i = 0; i < arr.length; i++) {
            int right = total - left - arr[i];
            if (left == right) {
                answer = i;
                break;
            }
            left += arr[i];
        }
        System.out.println("Equilibrium Index = " + answer);
    }
}