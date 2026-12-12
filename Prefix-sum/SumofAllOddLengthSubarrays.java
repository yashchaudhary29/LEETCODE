/**
 * Problem: Sum of All Odd Length Subarrays
 * Link: https://leetcode.com/problems/sum-of-all-odd-length-subarrays/description
 */

package LeetCode;
import java.util.Scanner;
public class SumofAllOddLengthSubarrays {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int n = scanner.nextInt();
        int[] arr = new int[n];
        System.out.print("Enter the elements of the array: ");
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }
        SumofAllOddLengthSubarrays solution = new SumofAllOddLengthSubarrays();
        int result = solution.sumOddLengthSubarrays(arr);
        System.out.println("Sum of all odd length subarrays: " + result);
    }

     public int sumOddLengthSubarrays(int[] arr) {
        int n= arr.length;
        int total=0;
        for(int i=0; i<n; i++){
            int left=i+1;
            int right=n-i;
            int totalSubarrays=left*right;
            int oddSubarray=(totalSubarrays+1)/2;
            total+=arr[i]*oddSubarray;
            
        }
        return total;
    }
}
