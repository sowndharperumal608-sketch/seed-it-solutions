/**
 * Problem: Q0.321 - Valid Anagram
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-30
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s= sc.next();
        String t= sc.next();
      if(s.length() != t.length())
      {
        System.out.println("false");
        return;
      }
      int[] count = new int[26];

      for(int i=0;i<s.length();i++)
        {
          count[s.charAt(i)- 'a']++;
          count[t.charAt(i)- 'a']--;
        }
      for(int i=0;i<26;i++)
        {
          if(count[i] !=0)
          {
            System.out.println("false");
            return;
          }
        }
      System.out.println("true");
    }
}
