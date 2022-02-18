package lee.adds;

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

    public static void main(String[] args) {
        var app = new Solution();
        int[] arr = new int[]{-1, 0, 1, 2, -1, -4};
        var ans = app.threeSum(arr);
        System.out.println(ans);
    }
}
