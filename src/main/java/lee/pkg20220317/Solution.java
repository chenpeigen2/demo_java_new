package lee.pkg20220317;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class Solution {
    //    https://leetcode-cn.com/problems/longest-word-in-dictionary/
    public String longestWord(String[] words) {
        String ans = "";
        Set<String> set = new HashSet<>();
        Collections.addAll(set, words);
        for (String s : set) {
            int n = s.length(), m = ans.length();
            if (n < m) continue;
            if (n == m && s.compareTo(ans) > 0) continue;
            boolean ok = true;
            for (int i = 1; i <= n && ok; i++) {
                String sub = s.substring(0, i);
                if (!set.contains(sub)) ok = false;
            }
            if (ok) ans = s;
        }
        return ans;
    }
}
