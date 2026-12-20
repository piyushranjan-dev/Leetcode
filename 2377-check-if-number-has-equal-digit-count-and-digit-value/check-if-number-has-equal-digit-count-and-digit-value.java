class Solution {
    public boolean digitCount(String num) {
        HashMap<Character,Integer> m=new HashMap<>();
        for(int i=0;i<num.length();i++){
            m.put(num.charAt(i),m.getOrDefault(num.charAt(i),0)+1);
        }
        for(int i=0;i<num.length();i++){
            int n=num.charAt(i)-'0';
            if(m.getOrDefault((char)(i+'0'),0)!=n) return false;
        }
        return true;
    }
}