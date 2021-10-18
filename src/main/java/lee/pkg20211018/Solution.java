package lee.pkg20211018;

public class Solution {
    public int findComplement(int num) {
        String s = Integer.toBinaryString(num);
        System.out.println(s);
        int len = s.length();
        int result = 0;
        for (int i = len - 1, j = 0; i >= 0; i--, j++) {
            char tmp = s.charAt(i);
            if (tmp == '0') {
                result += 1 << j;
            }
        }

        return result;
    }

    public static void main(String[] args) {
        var app = new Solution();
        var result = app.findComplement(2);
        System.out.println(result);
    }
}
