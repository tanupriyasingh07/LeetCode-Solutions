class Solution {
    public int longestValidSubarray(int[] nums) {
        int n=nums.length;
        int maxLen=0;

        for(int i=0; i<n; i++){
            Set<Long> seen=new HashSet<>();
            long sum=0;
            for(int j=i; j<n; j++){
                sum+=nums[j];
                seen.add((long) nums[j]);
                int len=j-i+1;
                if(sum % len==0 && !seen.contains(sum/len)) {
                    maxLen=Math.max(maxLen,len);
                }
            }
        }
        return maxLen;
    }
}