// 3005. Count Elements With Maximum Frequency

public class a76_maxFrequencyElements {
     public int maxFrequencyElements(int[] nums) {

        int[] freq = new int[101]; // 1 to 100 ni freq(ketli vakhat ave che)

        for(int num : nums){      // Step 1: Count frequency
            freq[num]++;
        }

        int max = 0;
        int f = 0;

        for(int i : freq){   // Step 2: Find maximum frequency
            if(max < i) max = i;
        }  

        for(int i : freq){  // Step 3: Count total occurrences of elements with max frequency
            if(max == i) f += i;
        }

        return f;

       
        
    }
    public static void main(String[] args) {
        
    }
}
