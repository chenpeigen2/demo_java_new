package pkg20210907;

public class Solution {
    public int balancedStringSplit(String s) {
        char[] arr = s.toCharArray();
        int count = 0;
        int rCount = 0;
        int lCount = 0;

        for (char c : arr) {
            if (c == 'R') {
                rCount++;
            } else {
                lCount++;
            }

            if ((rCount != 0 && lCount != 0) && rCount == lCount) {
                count++;
                lCount = 0;
                rCount = 0;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        var app = new Solution();
        var result = app.balancedStringSplit("RLRRRLLRLL");
        System.out.println(result);
    }
}
