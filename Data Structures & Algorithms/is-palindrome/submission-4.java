class Solution {
    public boolean isPalindrome(String s) {
        int pt1 = 0;
        int pt2 = s.length() - 1;


        while(pt1 <=pt2) {
            while (pt1 < pt2 && !valid(s.charAt(pt1))) {
                pt1++;
            } 

            while (pt1 < pt2 && !valid(s.charAt(pt2))) {
                pt2--;
            }

            if (Character.toLowerCase(s.charAt(pt1)) != Character.toLowerCase(s.charAt(pt2))) {
                return false;
            }

            pt1++;
            pt2--;
        }


        return true;
    }

    public boolean valid(char c) {
        if(('a' <= c && c<= 'z') ||('A' <= c && c<= 'Z') || ('0'<= c && c<= '9')) {
            return true;
        }

        return false;
    }
}
