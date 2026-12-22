
/**
 * Problm: Random Pick With Weight
 * Link: https://leetcode.com/problems/random-pick-with-weight/description
 */

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class RandomPickWithWeight {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("enter the length of array: ");
        int n = input.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the elements of w:");
        for (int i = 0; i < n; i++) {
            arr[i] = input.nextInt();
        }

        RandomPickWithWeight rw = new RandomPickWithWeight(arr);
        System.out.print("enter k: ");
        int k = input.nextInt();
        int[] result = new int[k];
        for (int i = 0; i < k; i++) {
            result[i] = rw.pickIndex();
        }

        System.out.println(Arrays.toString(result));
        input.close();
    }
    private final int sum;
    private final int[] prefix;
    private final Random random;

    public RandomPickWithWeight(int[] arr){
        prefix=new int[arr.length];
        random=new Random();
        int psum=0;
        for(int i=0; i<arr.length; i++){
            psum+=arr[i];
            prefix[i]=psum;
        }
        sum=psum;
    }

    public int pickIndex(){
        int target=random.nextInt(sum)+1;
        int left=0;
        int right=prefix.length-1;
        while(left<right){
            int mid=left+(right-left)/2;
            if(prefix[mid]<target){
                left=mid+1;
            }
            else{
                right=mid;
            }
        }
        return left;
    }
}
