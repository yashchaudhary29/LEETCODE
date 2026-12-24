
/**
 * Problem: Subarray Product Less Than K
 * Link: https://leetcode.com/problems/subarray-product-less-than-k/description
 */
import java.util.Scanner;

public class SubarrayProductLessThanK {
     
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
        
        SubarrayProductLessThanK sb = new SubarrayProductLessThanK();
        int result = sb.numSubarrayProductLessThanK(arr, k);

        System.out.println(result);
    }
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        if (k <= 1) return 0; 

        int prod = 1;
        int count = 0;
        int left = 0;

        for (int right = 0; right < nums.length; right++) {
            prod *= nums[right];

            while (left <= right && prod >= k) {
                prod /= nums[left];
                left++;
            }

            count += (right - left + 1);
        }

        return count;
    }
}

