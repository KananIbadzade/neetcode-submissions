class Solution {

    public String encode(List<String> strs) {
        String result = "";
        for (String s : strs) {
            result += s;
            result += '.';
        }

        return result;
    }

    public List<String> decode(String str) {
        List<String> s = new ArrayList<>();
        int start = 0;

        for(int i=0; i<str.length(); i++) {
            if (str.charAt(i) == '.') {
                s.add(str.substring(start, i));
                start = i+1;
            }
        }

        return s;
    }
}
