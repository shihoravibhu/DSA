// 3516. Find Closest Person

public class m31_findClosest {
   
    public int findClosest(int x, int y, int z) {

        int a = Math.abs(x-z);
        int b = Math.abs(y-z);

        if(a == b) return 0;

        int min = Math.min(a,b);

        if(min == a) return 1;
        else return 2;
        
    
}
    public static void main(String[] args) {
        
    }
}
