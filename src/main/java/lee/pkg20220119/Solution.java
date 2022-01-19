package lee.pkg20220119;

import java.util.HashSet;
import java.util.Set;

public class Solution {
    //    https://leetcode-cn.com/problems/contains-duplicate-ii/
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        Set<Integer> s = new HashSet<>();
        int len = nums.length;
//        0 1 2 3 4
        // idx4 and will remove idx0 k = 3
        for (int i = 0; i < len; i++) {
            if (i > k) {
                s.remove(nums[i - k - 1]);
            }
            if (!s.add(nums[i])) {
                return true;
            }
        }
        return false;
    }
}
