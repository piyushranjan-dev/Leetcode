class Solution {
    public int bulbSwitch(int n) {
        return (int)Math.sqrt(n);
    }
}
//        if(n==0||n==1) return n;
//         if(n==2) return 1;
//         int[] a=new int[n+1];
//         Arrays.fill(a,0);
//         for(int i=1;i<=n;i++){
//             for(int j=i;j<=n;j+=i){
//                 if(a[j]==1){
//                     a[j]=0;
//                 }else{
//                     a[j]=1;
//                 }
//             }
//         }
//         int c=0;
//         for(int i=1;i<a.length;i++){
//             if(a[i]==1){
//                 c++;
//             }
//         }
//         return c;
 