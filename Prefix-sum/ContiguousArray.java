/**
 * Problem: Contiguous Array
 * Link: https://leetcode.com/problems/contiguous-array/description
 */
import java.util.HashMap;
import java.util.Scanner;

public class ContiguousArray{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the length of Array: ");
        int n = input.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the element of Arrays: ");
        for(int i=0; i<n; i++){
            arr[i]=input.nextInt();
        }
        ContiguousArray cg = new ContiguousArray();
        int result= cg.findMaxLength(arr);
        System.out.println(result);
    }

    public int findMaxLength(int[] arr){
        HashMap<Integer, Integer> map=new HashMap<>();
        map.put(0, -1);
        int sum=0;
        int maxLen=0;
        for(int i=0; i<arr.length; i++){
            sum+=(arr[i]==0)? -1: 1;
            if(map.containsKey(sum)){
                maxLen = Math.max(maxLen, i - map.get(sum));
            }
            else{
                map.put(sum, i);
            }
        }
        return maxLen;
    }
}
