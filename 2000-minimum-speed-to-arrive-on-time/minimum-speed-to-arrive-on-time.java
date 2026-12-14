class Solution {
    public double findSpeed(int[] dist,int k){
        double total = 0;
        for(int i=0;i<dist.length-1;i++){
            total += Math.ceil(dist[i]/(double)k);
        }
        total+= dist[dist.length-1]/(double)k;
        return total;
    }
    public int minSpeedOnTime(int[] dist, double hour) {
        if (hour <= dist.length-1) return -1;
        int low = 1;
        int high = Integer.MAX_VALUE;
        while(low<high){
            int mid = low + (high - low) / 2;
            if(findSpeed(dist,mid)<=hour) high = mid;
            else low = mid+1;
        }
        if(findSpeed(dist,low)>hour) return -1;
        return low;
    }
}