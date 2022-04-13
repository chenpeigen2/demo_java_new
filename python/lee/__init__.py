from random import random
from typing import List
import random


class Solution(object):
    # https://leetcode-cn.com/problems/count-numbers-with-unique-digits/
    def countNumbersWithUniqueDigits(self, n):
        """
        :type n: int
        :rtype: int
        """
        # if n == 0:
        #     return 1
        # ans = 10
        # last = 9
        # for i in range(2, n + 1):
        #     cur = last * (10 - i + 1)
        #     ans += cur
        #     last = cur
        # return ans

        dp = [0 for i in range(9)]
        dp[0], dp[1] = 1, 10
        for i in range(2, n + 1):
            dp[i] = dp[i - 1] + (dp[i - 1] - dp[i - 2]) * (10 - (i - 1))
        return dp[n]

    # https://leetcode-cn.com/problems/number-of-lines-to-write-string/
    def numberOfLines(self, widths: List[int], s: str) -> List[int]:
        lines = 1
        width = 0
        for ch in s:
            needs = width[ord(ch) - ord('a')]
            if needs + width > 100:
                lines += 1
                width = needs
            else:
                width += needs

        return [lines, width]


# https://leetcode-cn.com/problems/insert-delete-getrandom-o1/
class RandomizedSet:

    def __init__(self):
        self.nums = []
        self.m = {}

    def insert(self, val: int) -> bool:
        if val in self.m.keys():
            return False
        self.m[val] = len(self.nums)
        self.nums.append(val)
        return True

    def remove(self, val: int) -> bool:
        if val not in self.m.keys():
            return False
        loc = self.m[val]
        self.nums[loc] = self.nums[-1]
        self.m[self.nums[-1]] = loc

        self.nums.pop()
        del self.m[val]

        return True

    def getRandom(self) -> int:
        return random.choice(self.nums)


if __name__ == '__main__':
    soul = Solution()
    soul.countNumbersWithUniqueDigits(7)
