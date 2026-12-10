package LeetCode;
/**
 * Problem: Maximum Score AfterSplitting a String
 * Link: https://leetcode.com/problems/maximum-score-after-splitting-a-string/description
 */

import java.util.*;


public class MaximumScoreAfterSplittingaString{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a String of '0' and '1': ");
        String s=input.next();
        MaximumScoreAfterSplittingaString obj =new MaximumScoreAfterSplittingaString();
        int result=obj.maxScore(s);
        System.out.println("Maximum Score is: " + result);
    }
    public int maxScore(String s) {
        int totalOnes=0;
        for(int i=0; i<s.length(); i++){
            if(s.charAt(i)=='1'){
                totalOnes++;
            }
        }
        int leftOnes=0;
        int max=0;
        for(int i=0;i<s.length()-1;i++){
            if(s.charAt(i)=='1') leftOnes++;
            int leftZeros=(i+1)-leftOnes;
            int rightOnes=totalOnes-leftOnes;
            int score= leftZeros+rightOnes;
            max=Math.max(max, score);
        }
        return max;
    }
}
