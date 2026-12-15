class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int n = nums.length;
        double sum = 0;
        double res =0;
        for(int i=0;i<k;i++){
            sum += nums[i];
        }
        res = sum/k;

        for(int i=k;i<nums.length;i++){
            sum = sum + nums[i] - nums[i-k];
            double res1 = sum/k;
            res = Math.max(res,res1);
        }
        return res;
    }
}