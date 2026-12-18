/**
 * Problem: The 67th 6-7 Integer Problem
 * Link: https://codeforces.com/problemset/problem/2218/B
 */

import java.util.Scanner;

public class The67th67integerProblem {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        if(input.hasNextInt()){
            int t =input.nextInt();
            while(t-->0){
                int sum=0;
                int max=Integer.MIN_VALUE;
                for(int i=0; i<7; i++){
                    int k=input.nextInt();
                    max=Math.max(max,k);
                    sum=sum-k;
                }
                System.out.println(sum+(2*max));
            }
        }
        input.close();
    }
}
