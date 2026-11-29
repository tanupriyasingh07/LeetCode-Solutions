class Solution {
    public long maxRevenue(int[] positions, int[] revenue, int gap, int boost) {
        int n=positions.length;
        long[] pr=new long[n];
        long[] su=new long[n];

        for(int i=0; i<n; i++){
            int p=lowerBound(positions,positions[i]-gap+1)-1;
            long take=revenue[i]+(p>=0 ? pr[p] : 0);
            pr[i]=Math.max(i>0 ? pr[i-1] : 0, take);
        }
        for(int i=n-1; i>=0; i--){
            int q=lowerBound(positions,positions[i]+gap);
            long take=revenue[i]+(q<n ? su[q] : 0);
            su[i]=Math.max(i+1<n ? su[i+1] : 0, take);
        }
        long ans=pr[n-1];
        long twoGap=2L*gap;
        for(int i=0; i<n; i++){
            int L=lowerBound(positions,positions[i]-twoGap+1)-1;
            int R=lowerBound(positions, positions[i]+twoGap);

            long curr=(long) boost*revenue[i]+(L>=0 ? pr[L] : 0)+(R<n ? su[R] : 0);
            ans=Math.max(ans,curr);
        }
        return ans;
    }

    private int lowerBound(int[] a, long t) {
        int s = 0, e = a.length;
        while (s < e) {
            int m = (s + e) >>> 1;
            if (a[m] < t)
                s = m + 1;
            else
                e = m;
        }
        return s;
    }
}