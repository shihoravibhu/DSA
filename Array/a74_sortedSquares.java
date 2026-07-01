// 977. Squares of a Sorted Array

import java.util.Arrays;

public class a74_sortedSquares {
     public int[] sortedSquares(int[] nums) {

        int[] arr = new int[nums.length];

        for(int i = 0 ; i < nums.length ; i++){
            arr[i] = nums[i] * nums[i];
        }

        Arrays.sort(arr);

        return arr;
        
    }
    public static void main(String[] args) {
        
    }
}
