package weeks2.week61;

import java.util.*;

public class Solution {
    public int countKDifference(int[] nums, int k) {
        int count = 0;
        Arrays.sort(nums);
        Map<Integer, Integer> m = new HashMap<>();
        for (int num : nums) {
            // 最大的那个数的 个数
            int value = m.getOrDefault(num, 0) + 1;
            // 第二个数的那个value的个数
            int tmp = m.getOrDefault(num - k, 0);
            count = count + tmp;
            m.put(num, value);
        }
        return count;
    }

    public int[] findOriginalArray(int[] changed) {
        if (changed.length % 2 != 0) {
            return new int[0];
        }
        int[] arr = new int[changed.length / 2];
        int index = 0;
        Map<Integer, Integer> m = new HashMap<>();
        Arrays.sort(changed);
        for (int v : changed) {
            m.put(v, m.getOrDefault(v, 0) + 1);
        }

        int i = m.getOrDefault(0, 0);
        if (i > 0) {
            if (i % 2 == 0) {
                for (int j = 0; j < i / 2; j++) {
                    arr[index++] = 0;
                }
            } else {
                return new int[0];
            }
        }

        for (; i < changed.length; i++) {
            int v = changed[i];

            if (m.getOrDefault(v, -1) > 0 && index < arr.length) {
                if (v % 2 != 0) {
                    if (m.getOrDefault(v * 2, -1) <= 0) {
                        return new int[0];
                    } else if (m.getOrDefault(v * 2, -1) > 0) {
                        m.put(v, m.get(v) - 1);
                        m.put(v * 2, m.get(v * 2) - 1);
                        arr[index++] = v;
                    }
                } else {
//                    if (m.getOrDefault(v / 2, -1) > 0) {
//                        m.put(v, m.get(v) - 1);
//                        m.put(v / 2, m.get(v / 2) - 1);
//                        arr[index++] = v / 2;
//                    }
                    if (m.getOrDefault(v * 2, -1) > 0) {
                        m.put(v, m.get(v) - 1);
                        m.put(v * 2, m.get(v * 2) - 1);
                        arr[index++] = v;
                    }
                }
            }
        }
        if (index != arr.length) {
            return new int[0];
        }
        return arr;
    }

    public static void main(String[] args) {
        int[] changed = new int[]{6, 3, 0, 1};
        var result = new Solution().findOriginalArray(changed);
        for (int i = 0; i < result.length; i++) {
            System.out.println(result[i]);
        }
    }
}
