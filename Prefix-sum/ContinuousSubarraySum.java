/**
  * Problem: Continuous Subarray Sum
  * Link: https://leetcode.com/problems/continuous-subarray-sum/description
  */

 import java.util.HashMap;
 import java.util.Scanner;

public class ContinuousSubarraySum {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.print("Enter the length of array: ");
        int n= input.nextInt();
        int[] arr= new int[n];
        System.out.println("Enter array element: ");
        for(int i=0; i<n; i++){
            arr[i]=input.nextInt();
        }
        System.out.print("Enter the value of K: ");
        int k = input.nextInt();

        ContinuousSubarraySum cs= new ContinuousSubarraySum();
        boolean result= cs.checkSubarraySum(arr, k);

        System.out.println(result);
    }
    public boolean checkSubarraySum(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, -1); 
        int sum = 0;
        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
            int r = sum % k;
            
            if (map.containsKey(r)) {
                if (i - map.get(r) >= 2) {
                    return true;
                }
            } else {
                map.put(r, i);
            }
        }
        return false;
    }
}
