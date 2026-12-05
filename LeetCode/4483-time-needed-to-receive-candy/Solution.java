class Solution {
    public int candyDistribution(int numAdults, int numChildren) {
        int time=0;
        numChildren++;
        while(numChildren>0){
            int servedA=Math.min(numAdults, 4);
            numAdults-=servedA;
            numChildren-=(12-servedA);

            if(numChildren<=0) return time;
            time+=5;
        }
        return time;
    }
}