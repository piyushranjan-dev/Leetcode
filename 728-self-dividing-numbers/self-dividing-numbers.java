class Solution {
    public List<Integer> selfDividingNumbers(int left, int right) {
        ArrayList<Integer> a=new ArrayList<>();
        while(left<=right){
            int aa=left;
            if(helper(aa,left)) a.add(left);
            left++;
        }
        return a;
    }
    boolean helper(int aa,int left){
        if(aa==0) return true;
        int b=aa%10;
        if(b==0||left%b!=0) return false;
        return helper(aa/10,left);
    }
}