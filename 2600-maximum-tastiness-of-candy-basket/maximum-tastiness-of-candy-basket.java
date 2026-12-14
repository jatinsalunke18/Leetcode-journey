class Solution {
    public int isPossible(int[] price,int mid){
        int count = 1;
        int last = price[0];
        for(int i=1;i<price.length;i++){
            if(price[i]-last>=mid){
                count++;
                last = price[i];
            }
        }
        return count;
    }
    public int maximumTastiness(int[] price, int k) {
        Arrays.sort(price);
        int low = 0;
        int high = price[price.length-1]-price[0];
        while(low<=high){
            int mid = (low+high)/2;
            if(isPossible(price,mid)>=k) low = mid+1;
            else high = mid-1;
        }
        return high;
    }
}