class Solution {
    public int singleNumber(int[] nums) {
        return ans(nums);
        
        
    }
    static int ans(int[] nums) {
        int unique=0;
        for(int n:nums){
            unique^=n;
        }
        return unique;

    }
}