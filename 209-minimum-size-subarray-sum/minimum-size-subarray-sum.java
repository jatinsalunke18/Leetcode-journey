class Solution {
    public boolean findArr(int[] nums,int k,int target){
        int sum = 0;
        for(int i=0;i<k;i++){
            sum += nums[i];
        }
        if(sum>=target) return true;
        for(int i=k;i<nums.length;i++){
            sum-=nums[i-k];
            sum+=nums[i];
            if(sum>=target) return true;
        }
        return false;
    }
    public int minSubArrayLen(int target, int[] nums) {
        int low = 1;
        int high = nums.length;
        while(low<high){
            int mid = (low+high)/2;
            if(findArr(nums,mid,target)){
                high = mid;
            }
            else low = mid+1;
        }
        if(findArr(nums,low,target)) return low;
        return 0;
    }
}