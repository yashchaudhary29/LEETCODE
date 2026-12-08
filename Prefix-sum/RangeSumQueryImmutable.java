/**
 * Problem: Range Sum Query Immutable
 * Link: https://leetcode.com/problems/range-sum-query-immutable/description
 */


import java.util.Scanner;
public class RangeSumQueryImmutable {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums = new int[n];
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        NumArray numArray = new NumArray(nums);
        int q = sc.nextInt();
        for (int i = 0; i < q; i++) {
            int left = sc.nextInt();
            int right = sc.nextInt();
            System.out.println(numArray.sumRange(left, right));
        }
        sc.close();
    }
}

class NumArray {
    private final int[] prefix;
    
    public NumArray(int[] nums) {
        prefix=new int[nums.length+1];
        for(int i=0; i<nums.length; i++){
            prefix[i+1]=prefix[i]+nums[i];
        }  
    }
    public int sumRange(int left, int right) {
        return prefix[right+1]-prefix[left];  
    }
}
