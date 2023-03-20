package lee.pkg20230320;

import java.util.Arrays;

public class Solution {
    char s[];
    int memo[][];

    //    https://leetcode.cn/problems/numbers-with-repeated-digits/solution/by-endlesscheng-c5vg/
    public int numDupDigitsAtMostN(int n) {
        s = String.valueOf(n).toCharArray();
        int m = s.length;
        memo = new int[m][1 << 9 + 1];
        for (int i = 0; i < m; i++) {
            Arrays.fill(memo[i], -1);
        }
        return n - f(0, 0, true, false);
    }

    int f(int i, int mask, boolean isLimit, boolean isNum) {
        if (i == s.length)
            return isNum ? 1 : 0;
        if (!isLimit && isNum && memo[i][mask] != -1)
            return memo[i][mask];
        int ret = 0;
        if (!isNum)
            ret = f(i + 1, mask, false, false);
        int up = isLimit ? s[i] - '0' : 9;
        for (int d = isNum ? 0 : 1; d <= up; d++) {
            if ((mask >> d & 1) == 0) {
                ret += f(i + 1, mask | (1 << d), isLimit && d == up, true);
            }
        }
        if (!isLimit && isNum) {
            memo[i][mask] = ret;
        }
        return ret;
    }
}
