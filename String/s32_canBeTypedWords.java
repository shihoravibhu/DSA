// 1935. Maximum Number of Words You Can Type

public class s32_canBeTypedWords {
     public int canBeTypedWords(String text, String brokenLetters) {
        
        int count = 0;
        boolean[] abc = new boolean[26];
        boolean flag = false;
       
        for(char ch : brokenLetters.toCharArray()){
            abc[ch-'a'] = true;
        }

        for(char ch : text.toCharArray()){

            if(ch == ' ' ){

                if(!flag) count++;             
                
                flag = false;
            }
            else{
         
                if(abc[ch - 'a']) {
                    flag = true;
                    
                }
            
            }
        }

        if(!flag) count++;

        return count;
        
    }
    public static void main(String[] args) {
        
    }
}
