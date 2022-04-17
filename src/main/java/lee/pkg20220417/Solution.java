package lee.pkg20220417;

import java.util.*;

public class Solution {

    //    https://leetcode-cn.com/problems/most-common-word/
    public String mostCommonWord(String paragraph, String[] banned) {
        String[] l = paragraph.split("[!?',;. ]+");
        Map<String, Integer> m = new HashMap<>();
        String ans = null;
        int cnt = 0;

        Set<String> s = new HashSet<>(Arrays.asList(banned));

        for (String word : l) {
            word = word.toLowerCase();
            if (s.contains(word)) continue;
            int c = m.getOrDefault(word, 0);
            if (c + 1 > cnt) {
                ans = word;
                cnt = c + 1;
            }
            m.put(word, c + 1);
        }
        return ans;
    }

    public static void main(String[] args) {
        var app = new Solution();
        var ans = app.mostCommonWord("Bob. hIt, baLl", new String[]{"bob", "hit"});
        System.out.println(ans);
    }
}
