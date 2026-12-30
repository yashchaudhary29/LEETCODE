
/**
 * Problem Contains Duplicate II
 * Link: https://leetcode.com/problems/contains-duplicate-ii/description
 */
import java.util.HashMap;
import java.util.Scanner;

public class ContainsDuplicateII {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("enterr the length of arr: ");
        int n =input.nextInt();
        int[] arr = new int[n];
        for(int i=0; i <n; i++){
            arr[i] = input.nextInt();
        }
        System.out.print("Enter the target Value: ");
        int k = input.nextInt();
        ContainsDuplicateII cd = new ContainsDuplicateII();
        boolean result = cd.containsNearbyDuplicate(arr, k);
        System.out.println(result);
    }
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i=0; i<nums.length; i++){
            if(map.containsKey(nums[i]) && (Math.abs(i-map.get(nums[i]))<=k)){
                return true;                
            }
            map.put(nums[i],i);
        }
        return false;
    }
}
