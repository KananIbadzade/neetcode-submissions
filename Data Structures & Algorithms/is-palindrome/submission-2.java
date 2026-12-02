class Solution {
        /*
        "wassaw !"
         01234567

         while(0<7): 

        */

    public boolean isPalindrome(String s) {
        s = s.toLowerCase();
        int i = 0;
        int j = s.length()-1;
       
        while( i < j) {
            while(i < s.length() && !isValid(s.charAt(i))) {
                i++;
            }
            while(j >= 0 && !isValid(s.charAt(j))) {
                j--;
            }
            
            if (i >= j) return true;

            if (s.charAt(i) !=s.charAt(j)) return false;

            i++;
            j--;
        }
        return true;
    }

    public boolean isValid(char c) {
        if('a' <= c && c <= 'z') {
            return true;
        } else if ('A' <= c && c <= 'Z') {
            return true;
        } else if ('0' <= c && c <= '9' ) {
            return true;
        } else {
            return false;
        }
    }
}
