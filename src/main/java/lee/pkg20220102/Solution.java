package lee.pkg20220102;

public class Solution {
    public int lastRemaining(int n) {
        int a1 = 1;
        int k = 0, cnt = n, step = 1;
        while (cnt > 1) {
            if ((k & 1) == 0) {
                // forward after
                a1 += step;
            } else {
                // re-forward after
                a1 = (cnt % 2 == 0) ? a1 : a1 + step;
            }
            k++;
            cnt >>= 1;
            step <<= 1;
        }
        return a1;
    }
}
