class Solution {
    public int findMirrorException(int[] nums) {
        Set<Integer> seen = new HashSet<>();
        for(int v : nums){
            seen.add(v);
        }
        for(int v : nums){
            int r=0;
            for(int copy=v; copy>0; copy /=10){
                r=r*10+(copy % 10);
            }
            if(!seen.contains(r)){
                return v;
            }
        }
        return -1;
    }
}