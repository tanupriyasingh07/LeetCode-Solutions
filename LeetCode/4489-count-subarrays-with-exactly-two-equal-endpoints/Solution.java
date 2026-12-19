class Solution {
    public int countSubarrays(int[] nums) {
        Set<Integer> seen=new HashSet<>();
        int validCount=0;

        for(int val:nums){
            if(!seen.add(val)){
                validCount++;
            }
        }
        return validCount;
    }
}