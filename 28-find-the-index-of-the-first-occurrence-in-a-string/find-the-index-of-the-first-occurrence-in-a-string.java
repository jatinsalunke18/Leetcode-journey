class Solution {
    public int strStr(String haystack, String needle) {
        int m = haystack.length();
        int n = needle.length();
        for(int i=0;i<=m-n;i++){
            String current = haystack.substring(i,i+n);
            if(current.equals(needle)){
                return i;
            }
        }
        return -1;
    }
}