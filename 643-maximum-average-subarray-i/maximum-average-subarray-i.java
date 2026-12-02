class Solution {
    public double findMaxAverage(int[] nums, int k) {
       double avgSum=0;
   double maxAvgSum = Double.NEGATIVE_INFINITY;
        int sum=0;
      int l=0;
      int r=k;
    for(int i=l;i<k;i++){
        sum=sum+nums[i];
    }
    avgSum=(double)sum/k;
    maxAvgSum=avgSum;
   for(int i=k;i<nums.length;i++){
    sum=sum-nums[l];
    sum=sum+nums[r];
    l++;
    r++;
    avgSum=(double)sum/k;
    maxAvgSum=Math.max(avgSum,maxAvgSum);
   }
   return maxAvgSum;
    }
}