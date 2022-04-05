package lee.adds;

import java.lang.annotation.Native;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Solution {
    //    https://leetcode-cn.com/problems/3sum/
    public List<List<Integer>> threeSum(int[] nums) {
        // -4 -1 -1 -1 0 1 2
        // -1 -1 2    -1 0 1
        List<List<Integer>> l = new ArrayList<>();
        int n = nums.length;
        if (n < 3) return l;
        Arrays.sort(nums);

        for (int i = 0; i < n; i++) {
            // 0 0 0
            if (nums[i] > 0) break;
            if (i > 0 && nums[i] == nums[i - 1]) continue;
            int j = i + 1, k = n - 1;
            while (j < k) {
                if (nums[i] + nums[j] + nums[k] == 0) {
                    l.add(Arrays.asList(nums[i], nums[j], nums[k]));
                    while (j < k && nums[j] == nums[j + 1]) j++;
                    while (j < k && nums[k] == nums[k - 1]) k--;
                    j++;
                    k--;
                } else if (nums[i] + nums[j] + nums[k] > 0) {
                    k--;
                } else {
                    j++;
                }
            }
        }
        return l;
    }

    //    https://leetcode-cn.com/problems/roman-to-integer/
//    s should be a valid roman integer
    //    若存在小的数字在大的数字的左边的情况，根据规则需要减去小的数字。对于这种情况，我们也可以将每个字符视作一个单独的值，若一个数字右侧的数字比它大，则将该数字的符号取反。
    public int romanToInt(String s) {
        char[] arr = s.toCharArray();
        int ans = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 'I') {
                if (i + 1 < arr.length && arr[i + 1] == 'V') {
                    i++;
                    ans += 4;
                } else if (i + 1 < arr.length && arr[i + 1] == 'X') {
                    i++;
                    ans += 9;
                } else {
                    ans += 1;
                }
            } else if (arr[i] == 'X') {
                if (i + 1 < arr.length && arr[i + 1] == 'L') {
                    i++;
                    ans += 40;
                } else if (i + 1 < arr.length && arr[i + 1] == 'C') {
                    i++;
                    ans += 90;
                } else {
                    ans += 10;
                }
            } else if (arr[i] == 'C') {
                if (i + 1 < arr.length && arr[i + 1] == 'D') {
                    i++;
                    ans += 400;
                } else if (i + 1 < arr.length && arr[i + 1] == 'M') {
                    i++;
                    ans += 900;
                } else {
                    ans += 100;
                }
            } else if (arr[i] == 'V') {
                ans += 5;
            } else if (arr[i] == 'L') {
                ans += 50;
            } else if (arr[i] == 'D') {
                ans += 500;
            } else if (arr[i] == 'M') {
                ans += 1000;
            }

        }
        return ans;
    }

    // you need to treat n as an unsigned value
//    https://leetcode-cn.com/problems/number-of-1-bits/
    public int hammingWeight(int n) {
        /**
         * A constant holding the maximum value an {@code int} can
         * have, 2<sup>31</sup>-1.
         */
//        @Native public static final int   MAX_VALUE = 0x7fffffff;
//        Integer.MAX_VALUE;
        int ans = 0;
        while (n != 0) {
            n -= (n & -n);
            ans++;
        }
        return ans;
    }

    public static void main(String[] args) {
        var app = new Solution();
        int[] arr = new int[]{-1, 0, 1, 2, -1, -4};
//        var ans = app.threeSum(arr);
        var ans = app.romanToInt("IV");
        System.out.println(ans);
    }
}
