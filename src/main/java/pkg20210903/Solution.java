package pkg20210903;

import java.util.Arrays;

public class Solution {
    public int[] smallestK(int[] arr, int k) {
        Arrays.sort(arr);

        int[] result = new int[k];

        for (int i = 0; i < k; i++) {
            result[i] = arr[i];
        }

        return result;
    }

    public static void main(String[] args) {
        System.out.println(1);
    }
}
