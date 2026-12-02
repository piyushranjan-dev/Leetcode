class Solution {
    public void solve(char[][] board) {
        int m=board.length;
        int n=board[0].length;
        boolean[][] visit=new boolean[m][n];
        Queue<int[]> q=new LinkedList<>();
        for (int i=0;i<m;i++) {
            if (board[i][0]=='O'&&!visit[i][0]) {
                q.offer(new int[]{i,0});
                visit[i][0]=true;
            }
            if (board[i][n-1]=='O'&&!visit[i][n-1]){
                q.offer(new int[]{i,n-1});
                visit[i][n-1]=true;
            }
        }
        for (int j=0;j<n;j++) {
            if (board[0][j]=='O'&&!visit[0][j]) {
                q.offer(new int[]{0,j});
                visit[0][j]=true;
            }
            if (board[m-1][j]=='O'&&!visit[m-1][j]) {
                q.offer(new int[]{m-1,j});
                visit[m-1][j]=true;
            }
        }
        int[] dr={-1,1,0,0};
        int[] dc={0,0,-1,1};
        while (!q.isEmpty()) {
            int[] curr=q.remove();
            int row=curr[0];
            int col=curr[1];
            for (int k=0;k<4;k++) {
                int nr=row+dr[k];
                int nc=col+dc[k];
                if (nr>=0&&nr<m&&nc>=0&&nc<n&&board[nr][nc]=='O'&&!visit[nr][nc]){
                    visit[nr][nc]=true;
                    q.offer(new int[]{nr,nc});
                }
            }
        }
        for (int i=0;i<m;i++) {
            for (int j=0;j<n;j++) {
                if (board[i][j]=='O'&&!visit[i][j]) {
                    board[i][j]='X';
                }
            }
        }
    }
}