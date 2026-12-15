class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int n = cardPoints.length;
        int max = 0;
        int sum = 0;
        for(int i=0;i<k;i++){
            sum +=cardPoints[i];
        }
        
        max = sum;
        // sum =0;
        int i =k-1;
        int j = n-1;
        while(i>=0){
            sum = sum + cardPoints[j] - cardPoints[i];
            max = Math.max(max,sum);
            j--;
            i--;
        }
        return max;
    }
}