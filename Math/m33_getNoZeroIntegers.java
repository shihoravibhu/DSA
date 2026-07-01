// 1317. Convert Integer to the Sum of Two No-Zero Integers

public class m33_getNoZeroIntegers {
    public boolean isZero(int n){
        while(n!=0){
            int rem = n % 10;
            if(rem == 0){
                return true;
            }
            n = n/10;
        }

        return false;
    }
    public int[] getNoZeroIntegers(int n) {

        // int left = n/2;  (wrong)
        // int right = (n%2==0) ? n/2 : (n/2)+1;

        // if(isZero(left) || isZero(right)){
        //     left++;
        //     right--;
        // }

        // return new int[]{left,right};

        int left=0,right=0;
        for(int i=1 ; i<=n ; i++){
            left = i;
            right = n-i;
            if(!isZero(left) && !isZero(right)){
                break;
            }
        }

        return new int[]{left,right};
    }
    public static void main(String[] args) {
        
    }
}
