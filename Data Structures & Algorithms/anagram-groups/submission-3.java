public class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> group = new HashMap<>();

        for (String s : strs) {
            char[] charArray = s.toCharArray();
            Arrays.sort(charArray);
            String SortedS = new String(charArray);

            if(!group.containsKey(SortedS)) {
                group.put(SortedS, new ArrayList<>());
            }
            group.get(SortedS).add(s);
        }

        return new ArrayList<>(group.values());
    }
}

