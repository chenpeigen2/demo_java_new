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


if __name__ == '__main__':
    soul = Solution()
    soul.countNumbersWithUniqueDigits(7)
