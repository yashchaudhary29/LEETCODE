package LeetCode;

/**
 * Problem: Stone Game II
 * Link: https://leetcode.com/problems/stone-game-ii/description
 */

import java.util.Scanner;

public class StoneGameII{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the length of piles: ");
        int n = input.nextInt();
        int[] piles=new int[n];
        System.out.println("Enter stones int the pile: ");
        for(int i=0; i<n; i++){
            piles[i]=input.nextInt();
        }
        StoneGameII sg = new StoneGameII();
        int result= sg.stoneGameII(piles);
        System.out.println(result);
    }
    public int stoneGameII(int[] piles) {
        int n = piles.length;
        int[] suffix = new int[n + 1];
        for (int i = n - 1; i >= 0; i--) {
            suffix[i] = suffix[i + 1] + piles[i];
        }

        Integer[][] memo = new Integer[n][n + 1];
        return dfs(0, 1, piles, suffix, memo);
    }

    private int dfs(int i, int M, int[] piles, int[] suffix, Integer[][] memo) {
        int n = piles.length;
        if (i >= n) {
            return 0;
        }
        if (i + 2 * M >= n) {
            return suffix[i];
        }
        if (memo[i][M] != null) {
            return memo[i][M];
        }

        int minOpponent = Integer.MAX_VALUE;
        for (int X = 1; X <= 2 * M; X++) {
            int nextM = Math.max(M, X);
            minOpponent = Math.min(minOpponent, dfs(i + X, nextM, piles, suffix, memo));
        }

        memo[i][M] = suffix[i] - minOpponent;
        return memo[i][M];
    }
}
