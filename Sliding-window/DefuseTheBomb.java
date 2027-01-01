
/**
 * Problem: Defuse The Bomb
 * Link: https://leetcode.com/problems/defuse-the-bomb/description
*/

import java.util.Arrays;
import java.util.Scanner;

public class DefuseTheBomb{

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

        DefuseTheBomb db = new DefuseTheBomb();
        int[] result = db.decrypt(arr, k);
        System.out.println(Arrays.toString(result));
        input.close();
    }
    public int[] decrypt(int[] code, int k) {
        int n = code.length;
        int[] arr = new int[n];

        if (k == 0) {
            return arr;
        }

        for (int i = 0; i < n; i++) {
            int sum = 0;
            if (k > 0) {
                for (int m = 1; m <= k; m++) {
                    sum += code[(i + m) % n];
                }
            } else {
                int steps = -k;
                for (int m = 1; m <= steps; m++) {
                    int idx = (i - m) % n;
                    if (idx < 0) idx += n;
                    sum += code[idx];
                }
            }
            arr[i] = sum;
        }

        return arr;
    }

}
