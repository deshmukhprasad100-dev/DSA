class Solution {
    public long appealSum(String s) {
        int[] last =new int[26];
        java.util.Arrays.fill(last,-1);
        long ans=0;
        long current =0;
        for(int i=0;i<s.length();i++) {
            char ch=s.charAt(i);
            int index=ch-'a';
            current+=i-last[index];
            last[index]=i;
            ans +=current;
        }
        return ans;
        
    }
}