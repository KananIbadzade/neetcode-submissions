class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int[] res = new int[temperatures.length];
        
        for(int i=0; i < temperatures.length; i++) {
            int days = 0;

            for (int j = i + 1; j < temperatures.length; j++) {
                days++;
                 if (temperatures[j] > temperatures[i]) { // Found a warmer temp!
                    res[i] = days; // Store the days count
                    break; // Stop searching for this 'i', move to next 'i'
                }
            }
        }

        return res;
    }
}
