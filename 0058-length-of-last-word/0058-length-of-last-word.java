class Solution {
    public int lengthOfLastWord(String s) {
        String[] arr=s.trim().split("\\s+");
        int count=0;
        for(int i=arr.length-1;i>=0;i--){
            char[] ch=arr[i].toCharArray();
            for(int j=0;j<ch.length;j++){
                count++;
            }
            break;
        }
        return count; 
    }
}