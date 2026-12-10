class Solution {
    public boolean isVowel(char ch){
        if(ch =='a'||ch =='e'||ch =='i'||ch =='o'||ch =='u') return true;
        return false;
    }
    public int maxVowels(String s, int k) {
        int count = 0;
        for(int i=0;i<k;i++){
            if(isVowel(s.charAt(i))) count++;
        }
        int mcount = count;
        for(int i=k;i<s.length();i++){
            if(isVowel(s.charAt(i))) count++;
            if(isVowel(s.charAt(i-k))) count--;
            mcount = Math.max(mcount,count);
        }
        return mcount;
    }
}