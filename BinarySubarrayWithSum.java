package LeetCode;


/**
 * Problem: Binary Subarray With Sum
 * Link: https://leetcode.com/problems/binary-subarrays-with-sum/description
 */
import java.util.HashMap;
import java.util.Scanner;

public class BinarySubarraysWithSum{
    public static void main(String[] args){
        Scanner input =new Scanner(System.in);
        System.out.print("Enter the length of array");
        int n=input.nextInt();
        int[] arr=new int[n];
        System.out.println("Enter hte elements of array: ");
        for(int i=0; i<n; i++){
            arr[i]=input.nextInt();
        }
        System.out.print("Enter the target: ");
        int goal=input.nextInt();

        BinarySubarraysWithSum bs =new BinarySubarraysWithSum();
        int result= bs.numSubarraysWithSum(arr, goal);
        System.out.println(result);
    }
    public int numSubarraysWithSum(int[] nums, int goal) {
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0,1);
        int psum=0; 
        int count=0;
        for(int i=0; i<nums.length; i++){
            psum+=nums[i];
            count += map.getOrDefault(psum - goal, 0);
            map.put(psum, map.getOrDefault(psum, 0) + 1);
        }

        return count;
    }
}
