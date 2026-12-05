class Solution {
    public int maxArea(int[] height) {
        int l=0;
        int r=height.length-1;
        int maxv=0;
        while(l<r){
            int c=Math.min(height[l], height[r])*(r-l);
            maxv=Math.max(maxv, c);
            if(height[l]<height[r]){
                l++;
            }
            else{
                r--;
            }
        }
        return maxv;
    }
}