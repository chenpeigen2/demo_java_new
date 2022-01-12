package lee.pkg20220112;

public class Solution {

//    接着，我们遍历数组，每遇到一个数字，我们将它和 small 和 mid 相比，若小于等于 small ，
//    则替换 small；否则，若小于等于 mid，则替换 mid；否则，若大于 mid，则说明我们找到了长度为 3 的递增数组！

    //    https://leetcode-cn.com/problems/increasing-triplet-subsequence/
    public boolean increasingTriplet(int[] nums) {
//        int before = nums[0];
//        for (int i = 1, cnt = 0; i < nums.length; i++) {
//            if (nums[i] > before) {
//                cnt++;
//            } else {
//                cnt = 0;
//            }
//            before = nums[i];
//            if (cnt == 2) {
//                return true;
//            }
//        }
//        return false;
        int len = nums.length;
        if (len < 3) {
            return false;
        }
        int small = Integer.MAX_VALUE, middle = Integer.MAX_VALUE;
        for (int v : nums) {
            if (v <= small) {
                small = v;
            } else if (v <= middle) {
                middle = v;
            } else if (v > middle) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        int[] arr = new int[]{1, 2, 3, 4, 5};

        var app = new Solution();
        var ans = app.increasingTriplet(arr);
        System.out.println(ans);
    }
}
