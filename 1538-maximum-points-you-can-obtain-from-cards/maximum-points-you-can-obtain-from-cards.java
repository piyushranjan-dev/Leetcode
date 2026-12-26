class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int Rsum=0;
        int Lsum=0;
        for(int i=0;i<k;i++){
            Lsum+=cardPoints[i];
        }
        int m=Lsum;
        int r=cardPoints.length-1;
        for(int i=k-1;i>=0;i--){
            Lsum-=cardPoints[i];
            Rsum+=cardPoints[r--];
            int to=Rsum+Lsum;
            m=Math.max(m,to);
        }
        return m;
    }
}