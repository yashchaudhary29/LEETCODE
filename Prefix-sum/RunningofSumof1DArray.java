/**
 * Problem: Running of Sum of 1D Array
 * Link: https://leetcode.com/problems/running-sum-of-1d-array/description
 */


import java.util.Scanner;

class RunningofSumof1DArray{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int n=input.nextInt();
        int[] nums=new int[n];
        System.out.println("Enter the elements of the array: ");
        for(int i=0;i<n;i++){
            nums[i]=input.nextInt();
        }
        Result obj =new Result();
        int[] result=obj.runningSum(nums);
        System.out.print("Running Sum of 1D Array is: ");
        for(int i=0;i<result.length;i++){
            System.out.print(result[i]+" ");
        }
    }
}

class Result {
    public int[] runningSum(int[] nums) {
        int prefix=0;
        for(int i=0; i<nums.length; i++){
            nums[i]=prefix+nums[i];
            prefix=nums[i];
        }
        return nums;
    }
}
