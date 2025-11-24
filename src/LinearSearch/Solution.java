package LinearSearch;

class Solution {
    public static int findNumbers(int[] nums) {
        int totalEvenCount = 0;
        for (int i = 0; i < nums.length; i++) {
            int number = nums[i];
            int count = 0;
            while (number > 0) {
                number = number / 10;
                if (number >= 0) {
                    count++;
                }
            }
            if (count % 2 == 0) {
                totalEvenCount++;
            }
        }
        return totalEvenCount;
    }


}
