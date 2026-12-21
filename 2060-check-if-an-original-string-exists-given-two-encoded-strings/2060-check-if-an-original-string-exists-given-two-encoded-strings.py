class Solution:
    def possiblyEquals(self, s1: str, s2: str) -> bool:
        def tok(s):
            res = []
            mx = 0
            i, L = 0, len(s)
            while i < L:
                if s[i].isdigit():
                    j = i
                    while j < L and s[j].isdigit():
                        j += 1
                    r = s[i:j]
                    sums = [{0}]
                    for k in range(1, len(r) + 1):
                        cur = set()
                        for l in (1, 2, 3):
                            if k - l >= 0:
                                x = int(r[k - l:k])
                                for p in sums[k - l]:
                                    cur.add(p + x)
                        sums.append(cur)
                    vals = list(sums[-1])
                    mv = max(vals)
                    if mv > mx:
                        mx = mv
                    res.append(vals)
                    i = j
                else:
                    res.append(s[i])
                    i += 1
            return res, mx

        A, x1 = tok(s1)
        B, x2 = tok(s2)
        if x1 == 0 and x2 == 0:
            return s1 == s2

        n, m = len(A), len(B)
        OFF = max(x1, x2) + 1
        ZERO = 1 << OFF
        NEG = ZERO - 1
        LE0 = (ZERO << 1) - 1
        SH = OFF + 1

        dp = [[0] * (m + 1) for _ in range(n + 1)]
        dp[0][0] = ZERO
        for i in range(n + 1):
            row = dp[i]
            nxt = dp[i + 1] if i < n else None
            a = A[i] if i < n else None
            for j in range(m + 1):
                mask = row[j]
                if not mask:
                    continue
                b = B[j] if j < m else None
                if a is not None:
                    if type(a) is list:
                        t = mask & LE0
                        if t:
                            for v in a:
                                nxt[j] |= t << v
                    else:
                        t = mask & NEG
                        if t:
                            nxt[j] |= t << 1
                if b is not None:
                    if type(b) is list:
                        t = mask >> OFF << OFF
                        if t:
                            for v in b:
                                row[j + 1] |= t >> v
                    else:
                        t = mask >> SH << SH
                        if t:
                            row[j + 1] |= t >> 1
                    if (mask & ZERO and a is not None
                            and type(a) is str and type(b) is str and a == b):
                        nxt[j + 1] |= ZERO
        return bool(dp[n][m] & ZERO)