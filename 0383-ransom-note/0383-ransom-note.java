class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        int[] freq=new int[128];
        for(int i=0;i<magazine.length();i++){
            freq[magazine.charAt(i)]++;
        }
        for(int j=0;j<ransomNote.length();j++){
            freq[ransomNote.charAt(j)]--;
            if(freq[ransomNote.charAt(j)]<0){
                return false;
            }
        }
        return true;
        
        
    }
}