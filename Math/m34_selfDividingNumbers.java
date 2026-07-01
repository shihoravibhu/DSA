// 728. Self Dividing Numbers

import java.util.ArrayList;
import java.util.List;

public class m34_selfDividingNumbers {
//     public List<Integer> selfDividingNumbers(int left, int right) {

//         ArrayList<Integer> list = new ArrayList<>();

//         boolean flag = false;

//         for(int i=left ; i<=right ; i++){

//             for(char ch : (String.valueOf(i)).toCharArray()){

//                 flag = false;

//                 if(ch == '0') break;

//                 else if(i % (ch-'0') == 0){
//                     flag = true;
//                 }

//                 if(!flag) break;
//             }

//             if(flag) list.add(i);
//         }

//         return list;
        
//     }



// or

    public List<Integer> selfDividingNumbers(int left, int right) {
        List<Integer> list = new ArrayList<>();

        for (int i = left; i <= right; i++) {
            if (isSelfDividing(i)) {
                list.add(i);
            }
        }
        return list;
    }

    private boolean isSelfDividing(int num) {
        for (char ch : String.valueOf(num).toCharArray()) {
            int digit = ch - '0';
            if (digit == 0 || num % digit != 0) {
                return false;
            }
        }
        return true;
    }


    public static void main(String[] args) {
        
    }
}
