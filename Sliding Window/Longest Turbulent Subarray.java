class Solution {
    public int maxTurbulenceSize(int[] arr) {
        int n=arr.length;
        int left=0;
        int prevSign=0;
        int maxLen=1;
        for(int i=1; i<n; i++){
            int currSign = Integer.compare(arr[i], arr[i-1]);
            if(currSign==0){
                left = i;
            }else if(currSign == prevSign){
                left=i-1;
            }
                maxLen = Math.max(maxLen, i-left+1);
                prevSign = currSign;
        }
        return maxLen;
    }
}
