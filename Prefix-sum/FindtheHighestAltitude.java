/**
 * Problem: 1732. Find the Highest Altitude
 * Link: https://leetcode.com/problems/find-the-highest-altitude/
 */

package LeetCode;
import java.util.Scanner;

public class FindtheHighestAltitude{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int[] gain = new int[n];
        for (int i = 0; i < n; i++) {
            gain[i] = scanner.nextInt();
        }
        FindtheHighestAltitude solution = new FindtheHighestAltitude();
        int maxAltitude = solution.largestAltitude(gain);
        System.out.println(maxAltitude);
    }
    public int largestAltitude(int[] gain) {
        int highest=0;
        int result=0;
        for(int i=0; i<gain.length; i++){
            highest+=gain[i];
            result=Math.max(highest, result);
        }
        return result;
    }
}
