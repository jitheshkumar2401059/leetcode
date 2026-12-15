class Solution {
    public boolean isPalindrome(String s) {
        char[]ch=s.toLowerCase().toCharArray();
        int first=0;
        int last=ch.length-1;
        while(first<last){
            if(!Character.isLetterOrDigit(ch[first])){
                first++; 
                continue;
            }
             if(!Character.isLetterOrDigit(ch[last])){
                last--;
                continue;
            }
            else if(ch[first]==ch[last]){
                first++;
                last--;
                continue;

            }else{
                return false;
            }
        }
        return true;
      
        
    }
}