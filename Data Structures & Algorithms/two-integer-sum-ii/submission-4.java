class Solution {
    public int[] twoSum(int[] numbers, int target) {
        /*
        -there is only one solution
        - array is sorted
        -pt1 != pt2

        numbers[pt1]+numbers[pt2] < target - > pt1++
        numbers[pt1]+numbers[pt2] > target - > pt2--
        numbers[pt1]+numbers[pt2] = target - > return [pt1, pt2]
        */

        int pt1 = 0;
        int pt2 = numbers.length -1;

        while(pt1<pt2) {
            int result = numbers[pt1]+numbers[pt2];
            if (result > target) {
                pt2--;
            } else if (result < target) {
                pt1++;
            }else if (result == target) {
                return new int[]{pt1 + 1, pt2 + 1};
            }
        }


        return new int[0];
    }
}

