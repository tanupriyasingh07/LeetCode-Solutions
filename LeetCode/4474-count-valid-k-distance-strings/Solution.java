class Solution {
    public int countValidStrings(int n, int k) {
        long mod=1000000007L;
        long total=1L;

        for(int i=0; i<n; i++){
            int ch=(i<k) ? 26 : 25;
            total=(total*ch)%mod;
        }
        return (int) total;
    }
}