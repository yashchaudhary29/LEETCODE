
/**
 * Problem: Maximum Population Year
 * Link: https://leetcode.com/problems/maximum-population-year/description
 */

import java.util.Scanner;

public class MaximumPopulationYear {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int n= input.nextInt();
        int[][] logs= new int[n][2];
        for (int idx = 0; idx < n; idx++) {
            for (int i = 0; i < 2; i++) {
                logs[idx][i]=input.nextInt();
                
            }
        }
        MaximumPopulationYear mpy= new MaximumPopulationYear();
        int result= mpy.maximumPopulation(logs);
        System.out.println(result);
    }
    public int maximumPopulation(int[][] logs) {
        int[] diff=new int[101];
        int offset = 1950;
        for(int[] log: logs){
            diff[log[0]-offset]++;
            diff[log[1]-offset]--;
        }
        int curr=0, maxPop=0, ansYear=offset;
        for(int i=0; i<101; i++){
            curr+=diff[i];
            if(curr>maxPop){
                maxPop=curr;
                ansYear=offset+i;
            }
        }
        return ansYear;
    }
}
