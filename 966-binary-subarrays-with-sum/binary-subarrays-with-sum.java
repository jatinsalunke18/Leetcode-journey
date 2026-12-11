class Solution {
    public int atMost(int[] nums,int k){
        int left = 0;
        int count = 0;
        int sum = 0;
        if(k < 0) return 0;
        for(int right = 0;right<nums.length;right++){
            sum += nums[right];
            while(left<nums.length && sum>k){
                sum-=nums[left];
                left++;
            }
            count+= right-left+1;
        }
        return count;
    }
    public int numSubarraysWithSum(int[] nums, int k) {
        return atMost(nums,k)-atMost(nums,k-1);
    }
}