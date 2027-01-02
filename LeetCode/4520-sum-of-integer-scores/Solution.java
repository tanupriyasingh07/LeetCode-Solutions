class Solution {
    public int scoresSum(int[] nums) {
        int t=0;
        for(int x: nums){
            int[] cnt=new int[10];
            for(int v=Math.abs(x); v>0; v/=10) cnt[v%10]++;
            for(int d=1; d<10; d++){
                if(cnt[d]>=2) t+=d*cnt[d];
            }
        }
        return t;
    }
}