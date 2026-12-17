class Solution {
    public int gcdOfOddEvenSums(int n) {
        return n;
    //     int sumE=0;
    //     int sumO=0;
    //     int j=n;
    //     for(int i=1;i<=2*n;i++){
    //         if(j==0) break;
    //         if(i%2==0){
    //             j--;
    //             sumE+=i;
    //         }
    //     }
    //     j=n;
    //     for(int i=1;i<=2*n;i++){
    //         if(j==0) break;
    //         if(i%2!=0) {
    //             j--;
    //             sumO+=i;
    //         }
    //     }
    //     System.out.print(sumE+" "+sumO);
    //     return helper(sumO,sumE);
    // }
    // int helper(int a,int b){
    //     if(b==0) return a;
    //     return helper(b,a%b);
    }
}