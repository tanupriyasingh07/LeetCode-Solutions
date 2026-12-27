class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
        while(x<100){
            int cost=(x<70) ? fastRate : slowRate;
            if(t<cost) break;
            t-=cost;
            x++;
        }
        return x;
    }
}