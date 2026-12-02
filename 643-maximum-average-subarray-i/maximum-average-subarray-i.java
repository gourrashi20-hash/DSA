// class Solution {
//     public double findMaxAverage(int[] nums, int k) {
//        double avgSum=0;
//    double maxAvgSum = Double.NEGATIVE_INFINITY;
//         int sum=0;
//       int l=0;
//       int r=k;
//     for(int i=l;i<k;i++){
//         sum=sum+nums[i];
//     }
//     avgSum=(double)sum/k;
//     maxAvgSum=avgSum;
//    for(int i=k;i<nums.length;i++){
//     sum=sum-nums[l];
//     sum=sum+nums[r];
//     l++;
//     r++;
//     avgSum=(double)sum/k;
//     maxAvgSum=Math.max(avgSum,maxAvgSum);
//    }
//    return maxAvgSum;
//     }
// }
class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int n=nums.length;
        int sum=0;
        for(int i=0;i<k;i++){
            sum+=nums[i];
        }
        int maxsum=sum;
        for(int i=k;i<n;i++){
            sum=sum-nums[i-k]+nums[i];
            if(sum>maxsum){
                maxsum=sum;
            }
        }
        return (double)maxsum/k;
    }
}