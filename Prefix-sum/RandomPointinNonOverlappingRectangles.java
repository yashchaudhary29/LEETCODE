package LeetCode;

/**
 * Problem:  Random Point in Non-overlapping Rectangles
 * Link: https://leetcode.com/problems/random-point-in-non-overlapping-rectangles/description
 */

import java.util.Arrays;
import java.util.Random;


public class RandomPointinNonOverlappingRectangles {
    public static void main(String[] args) {
        int[][] rects = {
            {-2, -2, 1, 1},
            {2, 2, 4, 6}
        };

        Solution obj = new Solution(rects);
        for (int i = 0; i < 5; i++) {
            int[] point = obj.pick();
            System.out.println(Arrays.toString(point));
        }
    }
}

class Solution {
    private int[][] rects;
    private int[] prefix;
    private Random rand = new Random();
    public Solution(int[][] rects) {
        this.rects = rects;
        this.prefix = new int[rects.length];
        int sum = 0;
        for (int i = 0; i < rects.length; i++) {
            sum += (rects[i][2] - rects[i][0] + 1) * (rects[i][3] - rects[i][1] + 1);
            prefix[i] = sum;
        }
    }

    public int[] pick() {
        int target = rand.nextInt(prefix[prefix.length - 1]) + 1;
        int idx = Arrays.binarySearch(prefix, target);
        if (idx < 0) idx = -idx - 1;
        int[] r = rects[idx];
        int x = r[0] + rand.nextInt(r[2] - r[0] + 1);
        int y = r[1] + rand.nextInt(r[3] - r[1] + 1);
        return new int[]{x, y};
    }
}
