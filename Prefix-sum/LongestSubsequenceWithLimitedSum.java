package LeetCode;

/**
 * Problem: Longest Subsequence With Limited Sum
 * Link: https://leetcode.com/problems/longest-subsequence-with-limited-sum/description
 */

import java.util.Arrays;
import java.util.Scanner;

public class LongestSubsequenceWithLimitedSum {
    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        System.out.print("Enter the length of nums:");
        int n =input.nextInt();
        int[] nums = new int[n];
        System.out.println("Enter the Elements of nums: ");
        for(int i=0; i<n; i++){
            nums[i]=input.nextInt();
        }
        System.out.print("Enter the length of Queries: ");
        int m =input.nextInt();
        int[] queries = new int[m];
        System.out.println("Enter the Queries: ");
        for(int i=0; i<m; i++){
            queries[i]=input.nextInt();
        }
        LongestSubsequenceWithLimitedSum ls= new LongestSubsequenceWithLimitedSum();
        int[] result= ls.answerQueries(nums, queries);
        System.out.println(result);
    }
    public int[] answerQueries(int[] nums, int[] queries) {
        int n=nums.length, m=queries.length;
        Arrays.sort(nums);
        for(int i = 1; i < n; i++) {
            nums[i] += nums[i - 1];
        }
        int[] ans = new int[m];
        for(int i = 0; i < m; i++) {
            int q = queries[i];
            int low = 0, high = n - 1;
            while(low <= high) {
                int mid = low + (high - low) / 2;
                if(nums[mid] == q) {
                    ans[i] = mid + 1;
                    break;
                }
                else if(nums[mid] < q) {
                    ans[i] = mid + 1;
                    low = mid + 1;
                }
                else {
                    high = mid - 1;
                }
            }
        }
        return ans;
    }
}
