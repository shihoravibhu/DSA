// 3541. Find Most Frequent Vowel and Consonant

import java.util.Arrays;

public class s31_maxFreqSum {
      public int maxFreqSum(String s) {

        if (s == null || s.length() == 0)
            return 0;

        int[] arr = new int[26];
        int[] vowel = new int[5];

        for (char ch : s.toCharArray()) {            

                if (ch == 'a')
                    vowel[0]++;
                else if (ch == 'e')
                    vowel[1]++;
                else if (ch == 'i')
                    vowel[2]++;
                else if (ch == 'o')
                    vowel[3]++;
                else if (ch == 'u')
                    vowel[4]++;
                else 
                arr[ch - 'a']++;          

        }

        Arrays.sort(arr);
        Arrays.sort(vowel);

      return vowel[4] + arr[25];
    }
    public static void main(String[] args) {
        
    }
}
