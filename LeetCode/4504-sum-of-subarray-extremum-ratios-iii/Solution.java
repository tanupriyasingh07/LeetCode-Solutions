class Solution {
    public long extremumRatioSum(int[] nums) {
        long t=0;
        long r=0;

        for(int i=0; i<nums.length; i++){
            if(i>0 && nums[i]==nums[i-1]){
                r++;
            } else{
                r=1;
            }
            t+=r;
        }
        return t;
    }
}