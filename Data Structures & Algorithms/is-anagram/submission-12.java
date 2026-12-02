class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) return false;

        char[] sSorted = new char[s.length()];
        char[] tSorted = new char[s.length()];

        sSorted= s.toCharArray();
        tSorted = t.toCharArray();

        Arrays.sort(sSorted);
        Arrays.sort(tSorted);

        for (int i=0; i<s.length(); i++) {
            if (sSorted[i] != tSorted[i]) {
                return false;
            }
        }

        return true;
    }
}
