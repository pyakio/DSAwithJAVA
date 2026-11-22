class Solution:
    def checkString(self, s: str) -> bool:
        seenB = False

        for c in s:
            if c == 'b':
                seenB = True
            elif c == 'a' and seenB:
                return False
        return True