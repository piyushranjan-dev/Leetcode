class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int n=temperatures.length;
        int[] ans=new int[n];
        Deque<Integer>s=new ArrayDeque<>();
        for (int i=0;i < n; i++) {
            while(!s.isEmpty()&&temperatures[i]>temperatures[s.peek()]) {
                int p=s.pop();
                ans[p]=i-p;
            }
            s.push(i);
        }
        return ans;
    }
}