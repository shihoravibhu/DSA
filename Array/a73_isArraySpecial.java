// 3151. Special Array I

public class a73_isArraySpecial {
     public boolean isArraySpecial(int[] nums) {

        if(nums.length == 1) return true;

        for(int i=1 ; i<nums.length ; i++){

            if(nums[i-1] % 2 == 0 && nums[i] % 2 == 0) return false;
            else if(nums[i-1] % 2 != 0 && nums[i] % 2 != 0) return false;
            
        }

        return true;
        
    }
    public static void main(String[] args) {
        
    }
}
