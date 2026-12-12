class Solution {
    public int minimumSize(int[] nums, int maxOperations) {
        int low=1;
        int high=0;
        for(int n:nums){
            high=Math.max(high,n);
        }

        int ans =high;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(maxop(nums,mid,maxOperations)){
                ans=mid;
                high=mid-1;
            }else{
                low=mid+1;
            }
        }
        return ans;
    }
    private boolean maxop(int[] nums, int mid,int maxOperations){
        int totalop=0;
        for(int num:nums){
            totalop+=(num-1)/mid;
            if(totalop>maxOperations){
                return false;
            }
        }
        return true;
    }
}