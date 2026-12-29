
/**
 * Problem: Shifting letters
 * Link: https://leetcode.com/problems/shifting-letters/description
*/

import java.util.Scanner;

public class ShiftingLetters{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("enter the string: ");
        String s= input.next();
        int n =s.length();
        int[] shifts = new int[n];
        System.out.println("enter the "+ s.length() +"numbers:");
        for(int i = 0; i<n; i++){
            shifts[i]=input.nextInt();
        }
        ShiftingLetters sl=new ShiftingLetters();
        String result = sl.shiftingLetters(s, shifts);
        System.out.println(result);

    }
    public String shiftingLetters(String s, int[] shifts) {
        long sum=0;
        for(int i=0; i<shifts.length; i++){
            sum+=shifts[i];
        }
        char[] ch= s.toCharArray();
        for(int i=0; i<shifts.length; i++){
            ch[i]=(char)((ch[i]-'a'+sum)%26+'a');
            sum-=shifts[i];
        }
        return new String(ch);
    }
}
