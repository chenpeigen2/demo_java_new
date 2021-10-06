package pkg20211006;

import java.util.*;

public class Solution {

    public int thirdMax(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for (int tmp : nums) {
            set.add(tmp);
        }
        List<Integer> l = set.stream().toList();

        l.sort((o1, o2) -> {
            if (o1 < o2) {
                return 1;
            } else if (o1 > o2) {
                return -1;
            }
            return 0;
        });

        return l.size() < 3 ? l.get(0) : l.get(2);
    }
}
