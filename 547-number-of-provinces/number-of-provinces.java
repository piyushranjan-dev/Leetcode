class Solution {
    public int findCircleNum(int[][] isConnected) {
       int m=isConnected.length;
       
       ArrayList<ArrayList<Integer>> adj=new ArrayList<>();

       for(int i=0;i<m;i++){
        adj.add(new ArrayList<>());
       }
       for(int i=0;i<m;i++){
        for(int j=i+1;j<m;j++){
            if(isConnected[i][j]==1){
                adj.get(i).add(j);
                adj.get(j).add(i);
            }
        }
       }
       boolean[] vaild=new boolean[m];
       int count=0;
       for(int i=0;i<m;i++){
            if(vaild[i]==false){
                count++;
                helper(adj,i,vaild);
            }
       }
       return count;
    }
    void helper(ArrayList<ArrayList<Integer>> adj,int i,boolean[] vist){
        Queue<Integer> q=new LinkedList<>();
        q.offer(i);
        vist[i]=true;
        while(!q.isEmpty()){
            int ans=q.remove();
            for(int j:adj.get(ans)){
                if(vist[j]==false){
                q.add(j);
                vist[j]=true;
                }
            }
        }
        
    }
}