class Solution {
    public int characterReplacement(String s, int k) {
        int freq[] = new int[26];
        int max = 0;
        int j = 0;
        int ans = 0;
        for(int i=0;i<s.length();i++){
            freq[s.charAt(i)-'A']++;
            max = Math.max(max,freq[s.charAt(i)-'A']);

            while((i-j+1) - max>k){
                freq[s.charAt(j)-'A']--;
                j++;
            }
            ans = Math.max(ans, i-j + 1);
        }
        return ans;
    }
}