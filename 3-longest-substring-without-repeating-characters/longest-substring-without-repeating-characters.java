class Solution {
    public int lengthOfLongestSubstring(String s) {
        int[] arr=new int[256];
        Arrays.fill(arr,-1);
        int r=0;
        int l=0;
        int max=0;
        int n=s.length();
        while(r<n){
            if(arr[s.charAt(r)]!=-1){
                if(l<=arr[s.charAt(r)]){
                    l=arr[s.charAt(r)]+1;
                }
            }
            int len=r-l+1;
            max=Math.max(max,len);
            arr[s.charAt(r)]=r;
            r++;
        }
        return max;
    }
}