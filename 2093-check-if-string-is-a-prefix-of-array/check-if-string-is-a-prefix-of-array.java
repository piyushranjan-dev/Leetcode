class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String str="";
        int i=0;
        int i11=0;
        while(i<words.length){
            str+=words[i];
            int n=str.length();
            int i1=i11;
            if(s.length()<i1+n) return false;
            String s1=s.substring(i1,i1+n);
            if(!str.equals(s1)) return false;
            i++;
            i11=i1+n;
            if(i11==s.length()) return true;
            str="";
        }
        return false;
    }
}