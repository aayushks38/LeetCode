import java.util.Arrays;

class Solution {

    int[][] dp;

    public boolean canPartition(int[] nums) {

        int sum = 0;

        for (int num : nums) {
            sum += num;
        }

        if (sum % 2 != 0) {
            return false;
        }

        int target = sum / 2;
        int n = nums.length;

        dp = new int[n][target + 1];

        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }

        return solve(n - 1, target, nums);
    }

    public boolean solve(int index, int target, int[] nums) {

        if (target == 0) {
            return true;
        }

        if (index == 0) {
            return nums[0] == target;
        }

        if (dp[index][target] != -1) {
            return dp[index][target] == 1;
        }

        boolean notTake = solve(index - 1, target, nums);

        boolean take = false;

        if (nums[index] <= target) {
            take = solve(index - 1, target - nums[index], nums);
        }

        boolean result = take || notTake;

        dp[index][target] = result ? 1 : 0;

        return result;
    }
}