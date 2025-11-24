package LinearSearch;

public class MaximumWealth {
    public static void main(String[] args) {

    }
    public static int maximumWealth(int[][] accounts) {
        int ans = Integer.MIN_VALUE;
        //person = row
        //account = col
        for (int[] ints : accounts) {
            //whenever you start a new col, take a new sum for that row
            int sum = 0;
            for (int anInt : ints) {
                sum = sum + anInt;
            }
            //now we have sum of accounts of person
            //check with over all ans
            if (sum > ans) {
                ans = sum;
            }
        }
        return ans;
    }
}
