class Solution {
    public int splitArray(int[] nums, int k) {
        int low=0;
        int high=0;
        for (int i = 0; i < nums.length; i++) {
            low = Math.max(low, nums[i]);
            high += nums[i];
        }
        while(low <= high){
            int mid= low + (high-low)/2;
            int count= countSubarrays(nums, mid);
            if(count>k){
                low= mid+1;
            }else{
                high = mid-1;
            }
        }
        return low;
    }
    public int countSubarrays(int[] nums, int mid){
        int count=1;
        int sum=0;
        for(int i=0; i<nums.length; i++){
            if (sum + nums[i] <= mid) {
                sum += nums[i];
            }else{
        count++;
        sum = nums[i];
        }
        }
        return count;

    }
}