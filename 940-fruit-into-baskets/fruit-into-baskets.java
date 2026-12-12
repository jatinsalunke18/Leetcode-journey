class Solution {
    public int totalFruit(int[] fruits) {
        int max = 0;
        HashMap<Integer,Integer> freq = new HashMap<>();
        int k = 0;
        for(int i=0;i<fruits.length;i++){
            freq.put(fruits[i],freq.getOrDefault(fruits[i],0)+1);
            while(freq.size()>2){
                freq.put(fruits[k], freq.get(fruits[k]) - 1);
                if(freq.get(fruits[k])==0) freq.remove(fruits[k]);
                k++;
            }
            max = Math.max(max,i-k+1);
        }
        return max;
    }
}