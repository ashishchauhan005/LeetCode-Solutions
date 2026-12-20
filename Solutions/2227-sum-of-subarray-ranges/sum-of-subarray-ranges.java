class Solution {
    public long subArrayRanges(int[] nums) {
        int n=nums.length;
        long ans=0;
        for(int i=0;i<n;i++){
            long min=1000000000;
            long max=-1000000000;
            for(int j=i;j<n;j++){
                if(max<nums[j]){
                    max=nums[j];
                }
                if(min>nums[j]){
                    min=nums[j];
                }
                ans+=max-min;
            }
        }
        return ans;
    }
}