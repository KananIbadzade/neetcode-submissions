class Solution {
    public int lengthOfLongestSubstring(String s) {
     /*
     ex: z x y z x y z
         l   r  

     ex: x z y z x y z
             l r 

    1. we need data structure for checking dublicates: Set
    2. we can do it in bigO(n) time by help of checking dublication in our Set 
    3. Aiming for bigO(n) time by use of bigO(n) space.
     */   

     Set<Character> set = new HashSet<>();
     int l=0;
     int n = s.length();
     int res = 0;

     for (int r=0; r < n; r++) {
        while(set.contains(s.charAt(r))) {
            set.remove(s.charAt(l));
            l++;
        }
        set.add(s.charAt(r));
        res = Math.max(res, r - l + 1);
     }

     return res;
    }
}
