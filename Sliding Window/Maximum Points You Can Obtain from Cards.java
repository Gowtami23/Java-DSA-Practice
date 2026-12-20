class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int n = cardPoints.length;
        int total=0;
        for(int i=0; i<n; i++){
            total +=cardPoints[i];
        }
        if(k==n){
            return total;
        }
        int windowSize = n - k;
        int windowSum = 0;

        for(int i = 0; i < windowSize; i++) {
            windowSum += cardPoints[i];
        }

        int min = windowSum;
        
        for(int i=windowSize; i<n; i++){
            windowSum +=cardPoints[i] - cardPoints[i-windowSize];
            min= Math.min(min, windowSum);
        }
        return total-min;
    }
}