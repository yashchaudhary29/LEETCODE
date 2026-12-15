/**
 * Problem: Check if All the Integers in a Range Are Covered
 * Link: https://leetcode.com/problems/check-if-all-the-integers-in-a-range-are-covered/description
 */

package LeetCode;
import java.util.Scanner;

public class CoveredRange{
    public static void main(String[] args){
        Scanner input= new Scanner(System.in);
        System.out.print("Enter the length of 2D ranges n: ");        int n = input.nextInt();
        int[][] ranges=new int[n][2];
        System.out.println("Enter Elements ranges");
        for(int i=0; i<n; i++){
            for(int j=0; j<2; j++){
                ranges[i][j]=input.nextInt();
            }
        }
        System.out.print("Enter left range: ");
        int left= input.nextInt();
        System.out.print("Enter right length");
        int right = input.nextInt();
        CoveredRange cr=new CoveredRange();
        boolean result= cr.isCovered(ranges, left,right);
        System.out.println(result);
    }
    public boolean isCovered(int[][] ranges, int left, int right) {
        for(int i=left; i<=right; i++){
            boolean k = false;
            for(int j=0; j<ranges.length; j++){
                if(i>=ranges[j][0] && i<=ranges[j][1]){
                    k=true;
                    break;
                }
            }
            if(!k){
            return false;
        }
        }
        return true;
    }
}
