class Solution {
    public long appealSum(String s) {
        long ans = 0;
        int n = s.length();
        int[] last = new int[26];
        Arrays.fill(last, -1);
        for (int i=0;i<n;i++) {
            int ch = s.charAt(i) - 'a';
            ans += (long)(i - last[ch]) * (n - i);
            last[ch] = i;
        }
        return ans;
    }
}