
class Solution {
    public int[] singleNumber(int[] nums) {
        return ans(nums);
    }

    static int[] ans(int[] nums) {
        int xor = 0;

        // XOR all elements
        for (int n : nums) {
            xor ^= n;
        }

        // Get rightmost set bit
        int bit = xor & (-xor);

        int a = 0;
        int b = 0;

        // Separate two unique numbers
        for (int n : nums) {
            if ((n & bit) == 0) {
                a ^= n;
            } else {
                b ^= n;
            }
        }

        return new int[]{a, b};
    }
}
