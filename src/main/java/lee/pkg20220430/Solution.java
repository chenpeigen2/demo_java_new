package lee.pkg20220430;

import java.util.Arrays;

public class Solution {

    //    https://leetcode-cn.com/problems/smallest-range-i/
    public int smallestRangeI(int[] nums, int k) {
        Arrays.sort(nums);
        if (nums[0] + k >= nums[nums.length - 1] - k) return 0;
        else return nums[nums.length - 1] - nums[0] - 2 * k;
    }

    public int smallestRangeI1(int[] nums, int k) {
        int max = nums[0], min = nums[0];
        for (int i : nums) {
            max = Math.max(max, i);
            min = Math.min(min, i);
        }
        return Math.max(0, max - min - 2 * k);
    }

    public static void main(String[] args) {
        var nums = new int[]{
                1, 3, 6
        };
        var app = new Solution();
        var ans = app.smallestRangeI(nums, 3);
        System.out.println(ans);
    }
}
