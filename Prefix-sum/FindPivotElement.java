/**
 * Problem: Find Pivot Element
 * Link: https://leetcode.com/problems/find-pivot-index/description/
 */

package LeetCode;

import java.util.Scanner;

public class FindPivotElement {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("enter the length of array");
        int n=input.nextInt();
        int[] nums=new int[n];
        for(int i=0; i<n; i++){
            nums[i]=input.nextInt();
        }
        Solution solution = new Solution();
        int result=solution.pivotIndex(nums);
        System.out.println(result);
    }
}
class Solution {
    public int pivotIndex(int[] nums) {
        int totalSum = 0;
        for (int num : nums) {
            totalSum += num;
        }

        int leftSum = 0;
        for (int i = 0; i < nums.length; i++) {
            int rightSum = totalSum - leftSum - nums[i];
            if (leftSum == rightSum) {
                return i;
            }
            leftSum += nums[i];
        }

        return -1;
    }
}
