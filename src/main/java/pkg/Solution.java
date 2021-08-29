package pkg;

import java.util.Arrays;

public class Solution {
    public int[] runningSum(int[] nums) {
        if (nums.length == 1) {
            return nums;
        }
        for (int i = 1; i < nums.length; i++) {
            nums[i] = nums[i] + nums[i - 1];
        }
        return nums;
    }

    int[] tmp;
    int[] arr;

    public int sumOddLengthSubarrays1(int[] arr) {
        int sum = 0;
        int[] tmp = new int[arr.length];
        tmp[0] = arr[0];
        for (int i = 1; i < tmp.length; i++) {
            tmp[i] = arr[i] + tmp[i - 1];
        }

        for (int i = 0; i < arr.length; i++) {
            for (int j = i; j < arr.length; j += 2) {
                if (i >= 1) {
                    sum = sum + tmp[j] - tmp[i - 1];
                } else {
                    sum = sum + tmp[j];
                }
            }
        }
        return sum;
    }

    public int sumOddLengthSubarrays(int[] arr) {
        int sum = 0;
        tmp = new int[arr.length];
        tmp[0] = arr[0];
        this.arr = arr;
        for (int i = 1; i < tmp.length; i++) {
            tmp[i] = arr[i] + tmp[i - 1];
        }

        for (int i = 0; i < arr.length; i++) {
            for (int j = i; j < arr.length; j += 2) {
                sum = sum + sumbetween(i, j);
            }
        }
        return sum;
    }

    int sumbetween(int i, int j) {
        if (i == j) {
            return arr[i];
        } else {
            int i1 = i - 1;
            if (i1 == -1) {
                return tmp[j];
            } else {
                return tmp[j] - tmp[i1];
            }
        }
    }

    public static void main(String[] args) {
        var app = new Solution();
        int[] arr = new int[]{1, 4, 2, 5, 3};
        var a = app.sumOddLengthSubarrays1(arr);
        System.out.println(a);
    }
}