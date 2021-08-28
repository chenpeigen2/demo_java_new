package pkg;

import java.util.Arrays;

public class Solution {
    public int[] runningSum(int[] nums) {
        if (nums.length == 1) {
            return nums;
        }
        for (int i = 1; i < nums.length; i++) {
            nums[i] = nums[i] + nums[i - 1];
        }
        return nums;
    }

    public static void main(String[] args) {
        var app = new Solution();
        int[] arr = new int[]{1, 2, 3, 4};
        var a = app.runningSum(arr);
        Arrays.stream(a).forEach(x -> {
            System.out.println(x);
        });
    }
}