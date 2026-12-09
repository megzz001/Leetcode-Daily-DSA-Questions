class Solution:
    def matchReplacement(self, s: str, sub: str, mappings: list[list[str]]) -> bool:
        allowed = defaultdict(set)

        for old, new in mappings:
            allowed[old].add(new)

        m = len(sub)

        for start in range(len(s) - m + 1):
            valid = True

            for j, c in enumerate(sub):
                actual = s[start + j]

                if actual != c and actual not in allowed[c]:
                    valid = False
                    break

            if valid:
                return True

        return False