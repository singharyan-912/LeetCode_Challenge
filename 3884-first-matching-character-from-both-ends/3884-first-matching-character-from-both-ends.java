class Solution {
    public int firstMatchingIndex(String s) {
        int m=s.length();
        for(int i=0;i<m;i++){
            for(int j=m-1;j>=0;j--){
                if(s.charAt(i)==s.charAt(m-i-1)){
                    return i;
                }
                break;
            }
        }
        return -1;
    }
}