class Solution {
    public int[] simulateArray(int[] nums, int k) {
        int a=nums.length;

        for(int s=0; s<k; s++){
            int[] u=Arrays.copyOf(nums,a);

            for(int i=0; i<a; i++){
                if(i>0 && nums[i]>nums[i-1]){
                    u[i]++;
                }
                if(i<a-1 && nums[i]<=nums[i+1]){
                    u[i]--;
                }
            }
            nums=u;
        }
        return nums;
    }
}