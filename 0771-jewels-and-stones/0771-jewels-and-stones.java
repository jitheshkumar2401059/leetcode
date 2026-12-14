class Solution {
    public int numJewelsInStones(String jewels, String stones) {
        char[] ch=jewels.toCharArray();
        char[] ch1=stones.toCharArray();
        int count =0;
        for(int i=0;i<ch.length;i++){

            for(int j=0;j<ch1.length;j++){
                if(ch[i]==ch1[j]){
                    count++;
                }

            }
        }
        return count++;

        
    }
}