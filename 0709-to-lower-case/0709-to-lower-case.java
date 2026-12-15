class Solution {
    public String toLowerCase(String s) {
        char[] ch=s.toCharArray();
        String n="";
        for(int i=0;i<ch.length;i++){
            if(ch[i]>='a'&&ch[i]<='z'){
                n=n+ch[i];
            }else{
                ch[i]=Character.toLowerCase(ch[i]);
                n=n+ch[i];
            }
        }
        return n;

        
    }
}