
/**
 * Problem: Find the Middle Index of Array
 * Link: https://leetcode.com/problems/find-the-middle-index-in-array/description/
 */


import java.util.Scanner;

public class MiddleIndexofArray {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("Enter the length of array");
        int n = input.nextInt();
        int[] arr=new int[n];
        System.out.println("Enter the elements: ");
        for(int i=0; i<n; i++){
            arr[i]=input.nextInt();
        }
        MiddleIndexofArray ma=new MiddleIndexofArray();
        int result= ma.findMiddleIndex(arr);
        System.out.println(result);
    }
     public int findMiddleIndex(int[] nums) {
        int preSum=0;
        int postSum=0;
        int totalSum=0;
        for(int i=0; i<nums.length; i++){
            totalSum+=nums[i];
        }
        for(int i=0; i<nums.length; i++){
            postSum=totalSum-preSum-nums[i];
            if(preSum==postSum){
                return i;
            }
            preSum=preSum+nums[i];
        }
        return -1;
    }
}
