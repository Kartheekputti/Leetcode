class Solution {
    public int numOfWays(int n) {

        long aba = 6;
        long abc = 6;
        int mod = 1000000007;
        for (int i=2;i<=n;i++) {

            long newAba = (3 * aba + 2 * abc) % mod;
            long newAbc = (2 * aba + 2 * abc) % mod;

            aba = newAba;
            abc = newAbc;
        }
        return (int)((aba + abc) % mod);
    }
}