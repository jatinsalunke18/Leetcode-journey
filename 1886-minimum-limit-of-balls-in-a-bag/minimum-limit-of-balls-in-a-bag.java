class Solution {
    public int opCount(int[] nums,int mid){
        int totalop = 0;
        for(int num:nums){
            int op =(int)Math.ceil(num/(double)mid)-1;
            totalop += op;
        }
        return totalop;
    }
    public int minimumSize(int[] nums, int maxOperations) {
        int low = 1;
        int high = nums[0];
        for(int i=0;i<nums.length;i++){
            high = Math.max(high,nums[i]);
        }
        while(low<high){
            int mid = (low+high) >> 1;
            if(opCount(nums,mid)>maxOperations){
                low = mid+1;
            }
            else high = mid;
        }
        return low;
    }
}