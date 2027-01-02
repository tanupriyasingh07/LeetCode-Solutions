class Solution {
    public int maximumPowerValue(int n) {
        if(n<=2) return 1;
        long x=1;
        while(x+1 <=n && x*Math.pow((double) x/(x+1), n-x-1)<1.0){
            x++;
        }
        return (int) modPow(x,n-x, 1_000_000_007L);
    }
    private long modPow(long base, long exp, long mod){
        long res=1;
        base%=mod;
        while(exp>0){
            if((exp&1)==1) res=(res*base) % mod;
            base=(base*base)%mod;
            exp>>=1;
        }
        return res;
    }
}