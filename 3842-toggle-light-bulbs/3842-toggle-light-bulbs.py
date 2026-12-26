class Solution:
    def toggleLightBulbs(self, bulbs: list[int]) -> list[int]:
        res = []
        for i in bulbs:
            if i in res:
                res.remove(i)
            else:
                res.append(i)
        return sorted(res)