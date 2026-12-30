class Solution {
    public void helper(int i,String temp,String s,List<String> ans){
        if(temp.length()==s.length()){
            ans.add(temp);
            return;
        }
        if(Character.isDigit(s.charAt(i))) helper(i+1,temp+s.charAt(i),s,ans);
        else{
            helper(i+1,temp+Character.toUpperCase(s.charAt(i)),s,ans);
            helper(i+1,temp+Character.toLowerCase(s.charAt(i)),s,ans);
        }
    }
    public List<String> letterCasePermutation(String s) {
        List<String> ans = new ArrayList<>();
        helper(0,"",s,ans);
        return ans;
    }
}