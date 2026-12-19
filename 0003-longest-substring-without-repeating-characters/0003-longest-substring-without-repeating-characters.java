class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> set=new HashSet<>();
        int n=s.length();
        int st=0;
        int e=0;
        int count=0;
        while(e<n){
            char ch=s.charAt(e);
            while(set.contains(ch)){
             set.remove(s.charAt(st));
             st++;   
            }
            count=Math.max(count,e-st+1);
            set.add(ch);
            e++;
        }
        return count;
    }
}