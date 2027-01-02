class Solution {
    boolean isNumeric(char a){
      if(a=='0'|| a=='1'|| a=='2' || a=='3' || a=='4'|| a=='5'|| a=='6'|| a=='7'|| a=='8'|| a=='9'){
        return true;
      }else{
        return false;
      }
    }
    public int secondHighest(String s) {
        int n=s.length();
        int max=-1;
        int max2=-1;
        for(int i=0;i<n;i++){
            char c=s.charAt(i);
         if(isNumeric(c)){
           if((c-'0')>max){
            max2=max;
            max=c-'0';
           }
           if((c-'0')>max2 && (c-'0')<max){
            max2=c-'0';
           }
         }else{
            continue;
         }

        }
        return max2;
    }
} 