package lee.apackage2023;

public class Solution {
    //    https://leetcode.cn/problems/count-integers-with-even-digit-sum
    public int countEven(int num) {
        int ans = 0;
        for (int i = 1; i <= num; ++i) {
            int s = 0;
            for (int x = i; x > 0; x /= 10) {
                s += x % 10;
            }
            if (s % 2 == 0) {
                ++ans;
            }
        }
        return ans;
    }

    //    https://leetcode.cn/problems/check-if-numbers-are-ascending-in-a-sentence/
    public boolean areNumbersAscending(String s) {
        String[] arr = s.split("[^0-9]+");
        int max = Integer.MIN_VALUE;
        for (String item : arr) {
            if (item.equals("")) continue;
            int value = Integer.parseInt(item);
            if (max < value) max = value;
            else return false;
        }
        return true;
    }

    //    https://leetcode.cn/problems/min-max-game/
    public int minMaxGame(int[] nums) {
        int n = nums.length;
        if (n == 1) return nums[0];
        int[] newNums = new int[n / 2];
        for (int i = 0; i < newNums.length; i++) {
            if (i % 2 == 0) {
                newNums[i] = Math.min(nums[2 * i], nums[2 * i + 1]);
            } else {
                newNums[i] = Math.max(nums[2 * i], nums[2 * i + 1]);
            }
        }
        return minMaxGame(newNums);
    }

    public static void main(String[] args) {
        var solu = new Solution();
        // 发送start split ignore

        /**
         * 中间有 “”
         * starting
         *  box has
         */
        solu.areNumbersAscending("starting 1 box has 3 blue 4 red 6 green and 12 yellow marbles5");
    }
}
