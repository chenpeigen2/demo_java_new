package lee.pkg20221226;

public class Solution {

    private static final int MOD = (int) 1e9 + 7;

    //    https://leetcode.cn/problems/count-number-of-homogenous-substrings/
    public int countHomogenous(String s) {
        long ans = 0;
        int i = 0, j = 0;
        int len = s.length();
        while (j < len) {
            if (s.charAt(i) == s.charAt(j)) {
                j++;
            } else {
                ans += (long) (j - i + 1) * (j - i) / 2;
                ans %= MOD;
                i = j;
            }
        }
        ans += (long) (j - i + 1) * (j - i) / 2;
        ans %= MOD;
        return (int) ans;
    }

    public static void main(String[] args) {
        var x = "zzzzz";
        var app = new Solution();
        var ans = app.countHomogenous(x);
        System.out.println(ans);

        System.out.println(1e2 + 7);
    }
}
