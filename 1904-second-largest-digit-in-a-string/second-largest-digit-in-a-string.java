class Solution {
    public int secondHighest(String s) {
        int[] arr=new int[s.length()];
        int c=0;
        for(int i=0;i<arr.length;i++){
            if(!(s.charAt(i)>='a'&&s.charAt(i)<='z')){
                arr[c++]=s.charAt(i)-'0';
            }
        }
        if(c<2) return -1;
        Arrays.sort(arr,0,c);
        int m=arr[c-1];
        for(int i=c-2;i>=0;i--){
            if(arr[i]!=m){
                return arr[i];
            }
        }
        return -1;
    }
}