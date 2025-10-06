public class MaxSubArray {
    public static void main(String[] args) {
        int[] arr = {1, -2, 3, 5, -1};
        int max = maxSubArraySum(arr);
        System.out.println("The maximum sum of subarray is: " + max);
    }

    public static int maxSubArraySum(int[] arr) {
        if (arr == null || arr.length == 0) {
            return 0;
        }
        int currentMax = arr[0];
        int maxSoFar = arr[0];
        for (int i = 1; i < arr.length; i++) {
            currentMax = Math.max(arr[i], currentMax + arr[i]);
            maxSoFar = Math.max(maxSoFar, currentMax);
        }
        return maxSoFar;
    }
}
