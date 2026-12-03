class Solution {
    public int countValidStrings(int n, int k) {
        long r=1;
        int i=0;
        long mo=1000000007;
        while(i<n&&i<k){
            r=(r*26)%mo;
            i++;
        }
        while(i<n){
            r=(r*25)%mo;
            i++;
        }
        return (int)(r%mo);
    }
}