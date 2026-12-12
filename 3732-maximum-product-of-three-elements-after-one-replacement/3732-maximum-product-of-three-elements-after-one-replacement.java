class Solution {
    public long maxProduct(int[] nums) {
        int n=nums.length;
        long first=Long.MIN_VALUE;
        for(int i=0;i<n;i++){
            nums[i]=Math.abs(nums[i]);
            first=Math.max(first,nums[i]);
        }
        long sec=Long.MIN_VALUE;
        int c=0;
        for(int x:nums){
            if(x<first && x>sec) sec=x;
            if(x==first) c++;
            if(c==2){
                sec=first;
                break;
            }
        }
        if(sec==Integer.MIN_VALUE) sec=first;        
        return first*sec*100000L;
    }
}