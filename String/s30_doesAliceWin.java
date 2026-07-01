// 3227. Vowels Game in a String

public class s30_doesAliceWin {
      public boolean doesAliceWin(String s) {

        // int vowel = 0;

        // for(char ch : s.toCharArray()){
        //     if(ch == 'a'  || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' ||
        //     ch == 'A'  || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U'){
        //         vowel++;
        //     }
        // }

        // if(vowel == 0) return false;

        // return true ;


        // or

         for(char ch : s.toCharArray()){
            
            if("aeiouAEIOU".indexOf(ch) != -1) return true;
        }

        return false;

        
    }
    public static void main(String[] args) {
        
    }
}
