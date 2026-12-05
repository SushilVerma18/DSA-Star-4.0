class Solution {
    public int missingNumber(int[] nums) {
        int n = nums.length;
        int sum = 0;

        for(int num : nums){
            sum += num;
        }

        long maxSum = (long) n * (n + 1) / 2;

        return (int) maxSum -  sum;
    }
}