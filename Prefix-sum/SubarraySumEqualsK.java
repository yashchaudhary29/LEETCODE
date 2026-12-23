package LeetCode;

/**
 * Problem: Subarray Sum Equals K
 * Link:https://leetcode.com/problems/subarray-sum-equals-k/description
 */


import java.util.HashMap;
import java.util.Scanner;

public class SubarraySumEqualsK {

    public static void main(String[] args) {

        Scanner input= new Scanner(System.in);

        System.out.print("Enter the length of Array: ");
        int n=input.nextInt();

        int[] arr=new int[n];

        System.out.println("Enter the Array element: ");
        for(int i=0; i<n; i++){
            arr[i]=input.nextInt();
        }

        System.out.print("Enter the target value: ");
        int k= input.nextInt();
        
        SubarraySumEqualsK sb = new SubarraySumEqualsK();
        int result = sb.subarraySum(arr, k);

        System.out.println(result);
    }

    public int subarraySum(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);
        int count = 0;
        int currSum = 0;

        for (int num : nums) {
            currSum += num;

            int needed = currSum - k;
            if (map.containsKey(needed)) {
                count += map.get(needed);
            }

            map.put(currSum, map.getOrDefault(currSum, 0) + 1);
        }

        return count;
    }
}
