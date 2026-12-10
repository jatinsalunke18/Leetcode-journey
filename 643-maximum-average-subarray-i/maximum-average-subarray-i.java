class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int sum = 0;
        for(int i=0;i<k;i++){
            sum += nums[i];
        }
        int msum = sum;
        for(int i=k;i<nums.length;i++){
            sum+= nums[i];
            sum-=nums[i-k];
            double avg =  sum/(k*1.0);
            msum = Math.max(msum,sum);
        }
        return msum/(k*1.0);
    }
}