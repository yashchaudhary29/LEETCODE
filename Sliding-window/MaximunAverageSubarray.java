
/**
 * Problem: Maximum Average Subarray
 * Link: https://leetcode.com/problems/maximum-average-subarray-i/description
 */
import java.util.Scanner;

public class MaximumAverageSubarray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("enterr the length of arr: ");
        int n =input.nextInt();
        int[] arr = new int[n];
        for(int i=0; i <n; i++){
            arr[i] = input.nextInt();
        }
        System.out.print("Enter the target Value: ");
        int k = input.nextInt();
        MaximumAverageSubarray ma = new MaximumAverageSubarray();
        double result = ma.findMaxAverage(arr, k);
        System.out.printf("%.5f%n",result);
    }
    public double findMaxAverage(int[] nums, int k) {
        double windowSum = 0.0;
        for (int i = 0; i < k; i++) {
            windowSum += nums[i];
        }

        double maxSum = windowSum;
        for (int i = k; i < nums.length; i++) {
            windowSum += nums[i] - nums[i - k];
            if (windowSum > maxSum) {
                maxSum = windowSum;
            }
        }
        return maxSum / k;
    }
}
