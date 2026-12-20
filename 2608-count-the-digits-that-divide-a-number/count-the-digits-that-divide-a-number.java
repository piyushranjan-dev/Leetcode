class Solution {
    public int countDigits(int num) {
        int c=0;
        int n=num;
        while(num>0){
            int n1=num%10;
            if(n%n1==0) c++;
            num/=10;
        }
        return c;
    }
}