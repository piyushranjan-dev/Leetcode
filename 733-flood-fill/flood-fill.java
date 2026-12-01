class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int n=image.length;
        int m=image[0].length;
        boolean[][] visit=new boolean[n][m];
        int[][] dis={{-1,0},{0,1},{1,0},{0,-1}};
        return helper(image,visit,n,m,sr,sc,dis,color,image[sr][sc]);
    }
    int[][] helper(int[][] image,boolean[][] visit,int n,int m,int i,int j,int[][] dis,int color,int c){
        Queue<int[]> q=new LinkedList<>();
        q.offer(new int[]{i,j});
        visit[i][j]=true;
        image[i][j]=color;
        while(!q.isEmpty()){
            int[] curr=q.remove();
            int x=curr[0];
            int y=curr[1];
            for(int i1=0;i1<dis.length;i1++){
                int k=x+dis[i1][0];
                int l=y+dis[i1][1];
                if(k>=0&&k<n&&l>=0&&l<m&&visit[k][l]==false&&image[k][l]==c){
                    visit[k][l]=true;
                    image[k][l]=color;
                    q.offer(new int[]{k,l});
                }
            }
        }
        return image;
    }
}