class Solution {
    public long subArrayRanges(int[] nums) {
        int n=nums.length;
        long ans=0;
        
        for(int i=0;i<n;i++){
            int left=1;int right=1;
            int j=i-1;
            while(j>=0 && nums[j]>nums[i]){
                left++;j--;
            }
            int k=i+1;
            while(k<n && nums[k]>=nums[i]){
                right++;k++;
            }
            ans-=(long)nums[i]*left*right;

            left=1;right=1;
            j=i-1;
            while(j>=0 && nums[j]<nums[i]){
                left++;j--;
            }
            k=i+1;
            while(k<n && nums[k]<=nums[i]){
                right++;k++;
            }
            ans+=(long)nums[i]*left*right;


        }
        return ans;
    }
}