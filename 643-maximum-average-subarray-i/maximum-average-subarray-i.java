class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int sum = 0;
        for(int i=0;i<k;i++){
            sum += nums[i];
        }
        double mavg = sum/(k*1.0);
        for(int i=k;i<nums.length;i++){
            sum+= nums[i];
            sum-=nums[i-k];
            double avg =  sum/(k*1.0);
            mavg = Math.max(mavg,avg);
        }
        return mavg;
    }
}