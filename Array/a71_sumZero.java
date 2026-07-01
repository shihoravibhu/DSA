// 1304. Find N Unique Integers Sum up to Zero

public class a71_sumZero {
     public int[] sumZero(int n) {
      
        int[] arr = new int[n];

        if(n%2 != 0){

        arr[0] = 0;

        int count = 1;
        for(int i=1 ; i<=n/2 ; i++){
            arr[i] = -count++;
        }

        count = 1;
        for(int i=n/2 + 1 ; i<n ; i++){
            arr[i] = count++;
        }
      
        }

        else{

        int count = 1;
        for(int i=0 ; i<n/2 ; i++){
            arr[i] = -count++;
        }

        count = 1;
        for(int i=n/2 ; i<n ; i++){
            arr[i] = count++;
        }

        }

         return arr;
    }
    public static void main(String[] args) {
        
    }
}
