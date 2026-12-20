class Solution {
    public long subArrayRanges(int[] nums) {
        int n=nums.length;
        long ans=0;
        for(int i=0;i<n;i++){
            int min=Integer.MAX_VALUE;
            int max=Integer.MIN_VALUE;
            for(int j=i;j<n;j++){
                if(max<nums[j]){
                    max=nums[j];
                }
                if(min>nums[j]){
                    min=nums[j];
                }
                ans+=(long)(max-min);
            }
        }
        return ans;
    }
}